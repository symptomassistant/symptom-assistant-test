package com.symptomassistant.symptom_assistant.ollama.dto;

import lombok.Data;

@Data
public class OllamaResponseDto {
    private String model;
    private String response;
    private boolean done;
}
