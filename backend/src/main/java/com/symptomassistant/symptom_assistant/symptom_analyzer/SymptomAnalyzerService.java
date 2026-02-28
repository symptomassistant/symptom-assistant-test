package com.symptomassistant.symptom_assistant.symptom_analyzer;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import com.symptomassistant.symptom_assistant.ollama.OllamaService;
import com.symptomassistant.symptom_assistant.symptom_analyzer.dto.AssistantMessageDto;
import com.symptomassistant.symptom_assistant.symptom_analyzer.entity.Symptom;
import io.github.resilience4j.retry.annotation.Retry;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Set;

@Service
public class SymptomAnalyzerService {
    private final OllamaService ollamaService;
    private final String symptomAnalysisPrompt;
    private final String assistantResponsePrompt;
    private final SymptomsDictionaryService symptomsDictionaryService;

    public SymptomAnalyzerService(
            OllamaService ollamaService,
            SymptomsDictionaryService symptomsDictionaryService
    ) {
        this.ollamaService = ollamaService;
        this.symptomsDictionaryService = symptomsDictionaryService;
        this.symptomAnalysisPrompt = this.readPrompt("symptom_analysis.txt");
        this.assistantResponsePrompt = this.readPrompt("assistant_response.txt");
    }

    public String readPrompt(String promptFileName) {
        try (InputStream is = getClass()
                .getClassLoader()
                .getResourceAsStream("prompts/" + promptFileName)) {
            if (is == null) {
                throw new IllegalStateException("Prompt not found");
            }

            return new String(is.readAllBytes(), StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new IllegalStateException(promptFileName + " loading failed");
        }
    }

    @Retry(name = "symptomAnalyzerRetry")
    public AssistantMessageDto getAssistantResponse(String content, List<Symptom> userSymptoms) throws JsonProcessingException {
        String prompt = assistantResponsePrompt
                + "\n\nsymptoms:\n"
                + userSymptoms.stream().map(Symptom::getName)
                + "\n\nСообщение пользователя:\n"
                + content;
        String rawResponse = ollamaService.generate(prompt);
        ObjectMapper mapper = new ObjectMapper();
        mapper.setPropertyNamingStrategy(PropertyNamingStrategies.SNAKE_CASE);
        return mapper.readValue(rawResponse, AssistantMessageDto.class);
    }

    @Retry(name = "symptomAnalyzerRetry")
    public List<Long> getSymptomsFromMessage(String content) throws JsonProcessingException {
        String prompt = symptomAnalysisPrompt
                + "\n\nsymptoms:\n"
                + symptomsDictionaryService.getSymptomsString()
                + "\n\nСообщение пользователя:\n"
                + content;
        String rawResponse = ollamaService.generate(prompt);
        ObjectMapper mapper = new ObjectMapper();
        Set<Long> ids = mapper.readValue(rawResponse, new TypeReference<>() {});

        return ids.stream()
                .distinct()
                .filter(symptomsDictionaryService.getAllIds()::contains)
                .toList();
    }
}
