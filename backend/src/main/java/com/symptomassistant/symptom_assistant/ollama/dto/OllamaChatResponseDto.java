package com.symptomassistant.symptom_assistant.ollama.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@Data
@AllArgsConstructor
@RequiredArgsConstructor
public class OllamaChatResponseDto {
    private String model;
    private OllamaChatMessage message;
}
