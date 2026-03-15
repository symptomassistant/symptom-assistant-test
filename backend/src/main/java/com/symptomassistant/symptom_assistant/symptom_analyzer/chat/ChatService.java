package com.symptomassistant.symptom_assistant.symptom_analyzer.chat;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.symptomassistant.symptom_assistant.symptom_analyzer.SymptomAnalyzerService;
import com.symptomassistant.symptom_assistant.symptom_analyzer.dto.AssistantMessageDto;
import com.symptomassistant.symptom_assistant.symptom_analyzer.dto.ChatDto;
import com.symptomassistant.symptom_assistant.symptom_analyzer.dto.MessageResponseDto;
import com.symptomassistant.symptom_assistant.symptom_analyzer.entity.*;
import com.symptomassistant.symptom_assistant.symptom_analyzer.repository.*;
import com.symptomassistant.symptom_assistant.user.entity.DoctorProfile;
import com.symptomassistant.symptom_assistant.user.entity.UserContact;
import com.symptomassistant.symptom_assistant.user.repository.DoctorProfileRepository;
import com.symptomassistant.symptom_assistant.user.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ChatService {
    private final ChatRepository chatRepository;
    private final MessageRepository messageRepository;
    private final SpecializationRepository specializationRepository;
    private final SymptomAnalyzerService symptomAnalyzerService;
    private final DoctorProfileRepository doctorProfileRepository;
    private final UserRepository userRepository;
    private final ContactsMessageRepository contactsMessageRepository;

    public ChatService(
            ChatRepository chatRepository,
            MessageRepository messageRepository,
            SpecializationRepository specializationRepository,
            SymptomAnalyzerService symptomAnalyzerService,
            DoctorProfileRepository doctorProfileRepository,
            UserRepository userRepository,
            ContactsMessageRepository contactsMessageRepository) {
        this.chatRepository = chatRepository;
        this.messageRepository = messageRepository;
        this.specializationRepository = specializationRepository;
        this.symptomAnalyzerService = symptomAnalyzerService;
        this.doctorProfileRepository = doctorProfileRepository;
        this.userRepository = userRepository;
        this.contactsMessageRepository = contactsMessageRepository;
    }

    @Transactional
    public MessageResponseDto processMessage(Long chatId, String content) throws JsonProcessingException {
        Chat chat = this.chatRepository.findById(chatId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "No such chat"));

        Message userMessage = new Message(chatId, MessageType.USER);
        userMessage.setUserPayload(new UserMessagePayload(userMessage, content));
        Message savedUserMessage = this.messageRepository.save(userMessage);

        Pageable pageable = PageRequest.of(0, 8, Sort.by("createdAt").descending());
        List<Message> messages = this.messageRepository.findByChatId(chatId, pageable).reversed();

        AssistantMessageDto dto = this.symptomAnalyzerService
                .getAssistantResponse(chat.getContext(), messages);

        Message assistantMessage = new Message(chatId, MessageType.ASSISTANT);
        assistantMessage.setAssistantPayload(new AssistantMessagePayload(
                assistantMessage,
                dto.possibleCauses(),
                dto.recommendations(),
                dto.urgency(),
                dto.doctors()
        ));
        Message savedAssistantMessage = this.messageRepository.save(assistantMessage);
        messages.add(assistantMessage);

        String newContext = symptomAnalyzerService.updateContext(chat.getContext(), messages);
        chatRepository.updateContextById(chatId, newContext);

        return new MessageResponseDto(savedUserMessage, savedAssistantMessage);
    }

    @Transactional
    public ChatDto create(Long userId, String title) {
        Chat chat = this.chatRepository.save(new Chat(userId, title));
        return new ChatDto(chat.getId(), chat.getTitle());
    }

    public List<Message> getMessages(Long chatId) {
        this.chatRepository.findById(chatId).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Chat not found")
        );
        Pageable pageable = PageRequest.of(0, 100, Sort.by("createdAt").ascending());
        return this.messageRepository.findByChatId(chatId, pageable);
    }

    public List<ChatDto> getChats(Long userId) {
        return this.chatRepository.findAllByUserIdOrderByIdDesc(userId, ChatDto.class);
    }

    @Transactional
    public void deleteChat(Long chatId) {
        this.chatRepository.findById(chatId).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Chat not found")
        );
        this.chatRepository.deleteById(chatId);
    }

    @Transactional
    public List<DoctorProfile> findDoctors(Long chatId) throws JsonProcessingException {
        Chat chat = this.chatRepository.findById(chatId)
                .orElseThrow(() ->  new ResponseStatusException(HttpStatus.NOT_FOUND, "Chat not found"));

        List<Long> specializationIds = this.symptomAnalyzerService.analyzeContext(chat.getContext());
        List<DoctorProfile> doctors = doctorProfileRepository.findAllBySpecializationIds(specializationIds);

        List<DoctorProfile> sortedDoctors = doctors.stream()
                .filter(d -> d.getLicense() != null && !d.getLicenseExpiryDate().isBefore(LocalDate.now()))
                .sorted(Comparator
                        .comparing((DoctorProfile d) ->
                                d.getEducation() == null
                                        || d.getDescription() == null
                                        || d.getEducation().isBlank()
                                        || d.getDescription().isBlank())
                        .thenComparing(DoctorProfile::getPracticeStartDate)
                )
                .limit(5)
                .toList();

        return sortedDoctors;
    }

    private String formatContacts(List<UserContact> contacts) {
        if (contacts == null || contacts.isEmpty()) {
            return "";
        }

        return contacts.stream()
                .map(contact -> {
                    String typeLabel = switch (contact.getType()) {
                        case PHONE -> "Телефон";
                        case EMAIL -> "Email";
                        case MESSENGER -> "Мессенджер";
                        case OTHER -> "Другие формы связи";
                    };

                    String primaryMark = Boolean.TRUE.equals(contact.getIsPrimary())
                            ? " (основной)"
                            : "";

                    return typeLabel + ": " + contact.getValue() + primaryMark;
                })
                .collect(Collectors.joining("\n"));
    }

    @Transactional
    public ContactsMessage getDoctorsContacts(Long chatId, Long doctorId) {
        String content = formatContacts(
                userRepository.findById(doctorId).orElseThrow(() ->
                    new ResponseStatusException(HttpStatus.NOT_FOUND, "No such doctor"))
                    .getContacts());
        ContactsMessage message = new ContactsMessage(
                chatId,
                doctorId,
                content
        );
       return contactsMessageRepository.save(message);
    }
}
