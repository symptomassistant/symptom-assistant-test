package com.symptomassistant.symptom_assistant.symptom_analyzer.dto;

import java.util.List;

public record ResponseDto(
        List<String> describedSymptoms,
        List<String> possibleCauses,
        UrgencyStatus urgency,
        List<String> recommendations,
        List<String> doctors
) {}
