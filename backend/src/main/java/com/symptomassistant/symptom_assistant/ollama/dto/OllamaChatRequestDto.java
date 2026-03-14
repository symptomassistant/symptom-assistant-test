package com.symptomassistant.symptom_assistant.ollama.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.RequiredArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@RequiredArgsConstructor
public class OllamaChatRequestDto {
    private String model;
    private List<OllamaChatMessage> messages;
    private boolean stream;
}
