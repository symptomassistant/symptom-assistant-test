package com.symptomassistant.symptom_assistant.ollama.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@Data
@AllArgsConstructor
@RequiredArgsConstructor
public class OllamaPromptRequestDto {
    private String model;
    private String prompt;
    private boolean stream;
    private Integer maxTokens;
}
