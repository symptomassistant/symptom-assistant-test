package com.symptomassistant.symptom_assistant.user.dto;

import com.symptomassistant.symptom_assistant.user.entity.ContactType;

public record ContactDto(
        ContactType type,
        String value,
        Boolean isPrimary
) {}