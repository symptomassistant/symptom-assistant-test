package com.symptomassistant.symptom_assistant.symptom_analyzer;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.symptomassistant.symptom_assistant.symptom_analyzer.dto.AssistantMessageDto;
import com.symptomassistant.symptom_assistant.symptom_analyzer.entity.AssistantMessage;
import com.symptomassistant.symptom_assistant.symptom_analyzer.entity.Chat;
import com.symptomassistant.symptom_assistant.symptom_analyzer.entity.Symptom;
import com.symptomassistant.symptom_assistant.symptom_analyzer.entity.UserMessage;
import com.symptomassistant.symptom_assistant.symptom_analyzer.repository.AssistantMessageRepository;
import com.symptomassistant.symptom_assistant.symptom_analyzer.repository.ChatRepository;
import com.symptomassistant.symptom_assistant.symptom_analyzer.repository.SymptomRepository;
import com.symptomassistant.symptom_assistant.symptom_analyzer.repository.UserMessageRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ChatService {
    private final ChatRepository chatRepository;
    private final UserMessageRepository userMessageRepository;
    private final AssistantMessageRepository assistantMessageRepository;
    private final SymptomRepository symptomRepository;
    private final SymptomAnalyzerService symptomAnalyzerService;

    public ChatService(
            ChatRepository chatRepository,
            UserMessageRepository userMessageRepository,
            AssistantMessageRepository assistantMessageRepository,
            SymptomRepository symptomRepository,
            SymptomAnalyzerService symptomAnalyzerService
    ) {
        this.chatRepository = chatRepository;
        this.userMessageRepository = userMessageRepository;
        this.assistantMessageRepository = assistantMessageRepository;
        this.symptomRepository = symptomRepository;
        this.symptomAnalyzerService = symptomAnalyzerService;
    }

    public AssistantMessageDto processMessage(Long chatId, String content) throws JsonProcessingException {
        this.userMessageRepository.save(new UserMessage(chatId, content));

        List<Long> messageSymptoms = this.symptomAnalyzerService.getSymptomsFromMessage(content);
        this.chatRepository.addSymptomsToChat(chatId, messageSymptoms);

        List<Symptom> userSymptoms = this.symptomRepository.findAllByChatId(chatId);
        AssistantMessageDto dto = this.symptomAnalyzerService.getAssistantResponse(content, userSymptoms);
        this.assistantMessageRepository.save(
                new AssistantMessage(
                    chatId,
                    dto.possibleCauses(),
                    dto.recommendations(),
                    dto.urgency()
            )
        );

        return dto;
    }

    public void createChat(Long userId) {
        this.chatRepository.save(new Chat(userId));
    }
}
