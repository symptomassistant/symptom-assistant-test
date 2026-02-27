package com.symptomassistant.symptom_assistant.symptom_analyzer;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.symptomassistant.symptom_assistant.ollama.OllamaService;
import com.symptomassistant.symptom_assistant.symptom_analyzer.dto.ResponseDto;
import io.github.resilience4j.retry.annotation.Retry;
import org.springframework.stereotype.Service;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.PropertyNamingStrategies;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

@Service
public class SymptomAnalyzerService {
    private final OllamaService ollamaService;
    private final String basePrompt;

    public SymptomAnalyzerService(OllamaService ollamaService) {
        this.ollamaService = ollamaService;

        try (InputStream is = getClass()
                .getClassLoader()
                .getResourceAsStream("prompts/symptom-analysis.txt")) {
            if (is == null) {
                throw new IllegalStateException("Base prompt not found");
            }

            this.basePrompt = new String(is.readAllBytes(), StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new IllegalStateException("Base prompt loading failed");
        }
    }

    @Retry(name = "symptomAnalyzerRetry")
    public ResponseDto getResponse(String message) throws JsonProcessingException {
        String prompt = basePrompt
                + "\n\nСообщение пользователя:\n"
                + message;
        String rawResponse = ollamaService.generate(prompt);
        ObjectMapper mapper = new ObjectMapper();
        mapper.setPropertyNamingStrategy(PropertyNamingStrategies.SNAKE_CASE);
        return mapper.readValue(rawResponse, ResponseDto.class);
    }
}
