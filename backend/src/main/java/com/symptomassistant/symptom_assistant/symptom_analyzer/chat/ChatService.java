package com.symptomassistant.symptom_assistant.symptom_analyzer.chat;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.symptomassistant.symptom_assistant.symptom_analyzer.SymptomAnalyzerService;
import com.symptomassistant.symptom_assistant.symptom_analyzer.dto.AssistantMessageDto;
import com.symptomassistant.symptom_assistant.symptom_analyzer.dto.ChatDto;
import com.symptomassistant.symptom_assistant.symptom_analyzer.dto.MessageResponseDto;
import com.symptomassistant.symptom_assistant.symptom_analyzer.entity.*;
import com.symptomassistant.symptom_assistant.symptom_analyzer.repository.*;
import jakarta.transaction.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.OffsetDateTime;
import java.util.List;

@Service
public class ChatService {
    private final ChatRepository chatRepository;
    private final MessageRepository messageRepository;
    private final SymptomRepository symptomRepository;
    private final SymptomAnalyzerService symptomAnalyzerService;

    public ChatService(
            ChatRepository chatRepository,
            MessageRepository messageRepository,
            SymptomRepository symptomRepository,
            SymptomAnalyzerService symptomAnalyzerService
    ) {
        this.chatRepository = chatRepository;
        this.messageRepository = messageRepository;
        this.symptomRepository = symptomRepository;
        this.symptomAnalyzerService = symptomAnalyzerService;
    }

    @Transactional
    public MessageResponseDto processMessage(Long chatId, String content) throws JsonProcessingException {
        Message userMessage = new Message(chatId, OffsetDateTime.now(), MessageType.USER);
        userMessage.setUserPayload(new UserMessagePayload(userMessage, content));
        Message savedUserMessage = this.messageRepository.save(userMessage);

        List<Long> messageSymptoms = this.symptomAnalyzerService.getSymptomsFromMessage(content);
        this.chatRepository.addSymptomsToChat(chatId, messageSymptoms);

        List<Symptom> userSymptoms = this.symptomRepository.findAllByChatId(chatId);
        AssistantMessageDto dto = this.symptomAnalyzerService.getAssistantResponse(content, userSymptoms);

        Message assistantMessage = new Message(chatId, OffsetDateTime.now(), MessageType.ASSISTANT);
        assistantMessage.setAssistantPayload(new AssistantMessagePayload(
                assistantMessage,
                dto.possibleCauses(),
                dto.recommendations(),
                dto.urgency(),
                dto.doctors()
        ));
        Message savedAssistantMessage = this.messageRepository.save(assistantMessage);

        return new MessageResponseDto(savedUserMessage, savedAssistantMessage);
    }

    public ChatDto create(Long userId, String title) {
        Chat chat = this.chatRepository.save(new Chat(userId, title));
        return new ChatDto(chat.getId(), chat.getTitle());
    }

    public List<Message> getMessages(Long chatId) {
        this.chatRepository.findById(chatId).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Chat not found")
        );
        return this.messageRepository.findChatById(chatId);
    }

    public List<ChatDto> getChats(Long userId) {
        return this.chatRepository.findAllByUserIdOrderByIdDesc(userId, ChatDto.class);
    }

    public void deleteChat(Long chatId) {
        this.chatRepository.findById(chatId).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Chat not found")
        );
        this.chatRepository.deleteById(chatId);
    }
}
