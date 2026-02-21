package com.symptomassistant.symptom_assistant.ollama;

import com.symptomassistant.symptom_assistant.ollama.dto.OllamaRequestDto;
import com.symptomassistant.symptom_assistant.ollama.dto.OllamaResponseDto;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@Service
public class OllamaService {
    private final WebClient webClient;
    private final OllamaProperties properties;

    public OllamaService(WebClient webClient, OllamaProperties properties) {
        this.webClient = webClient;
        this.properties = properties;
    }

    public String generate(String question, String model) {
        OllamaRequestDto request = new OllamaRequestDto(model, question, properties.defaultStream(), 10);
        try {
            OllamaResponseDto response = webClient.post()
                    .uri("/api/generate")
                    .bodyValue(request)
                    .retrieve()
                    .bodyToMono(OllamaResponseDto.class)
                    .block();
            return response != null ? response.getResponse() : "No response";
        } catch (Exception e) {
            return e.getMessage();
        }
    }

    public String generate(String question) {
        return this.generate(question, properties.defaultModel());
    }
}