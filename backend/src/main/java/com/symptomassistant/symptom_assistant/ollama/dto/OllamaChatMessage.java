package com.symptomassistant.symptom_assistant.ollama.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class OllamaChatMessage {
    private OllamaChatRole role;
    private String content;
}
