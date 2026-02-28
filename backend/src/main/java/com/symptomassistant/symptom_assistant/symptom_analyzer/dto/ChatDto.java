package com.symptomassistant.symptom_assistant.symptom_analyzer.dto;

import com.symptomassistant.symptom_assistant.symptom_analyzer.entity.Message;

import java.util.List;

public record ChatDto (
        List<Message> messages
) {}
