package com.symptomassistant.symptom_assistant.symptom_analyzer.dto;

import com.symptomassistant.symptom_assistant.symptom_analyzer.entity.Message;

public record MessageResponseDto (
        Message userMessage,
        Message assistantMessage
) {}