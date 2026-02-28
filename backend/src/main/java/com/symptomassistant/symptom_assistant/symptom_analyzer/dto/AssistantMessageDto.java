package com.symptomassistant.symptom_assistant.symptom_analyzer.dto;

import java.util.List;

public record AssistantMessageDto(
        List<String> possibleCauses,
        UrgencyStatus urgency,
        List<String> recommendations,
        List<String> doctors
) {}
