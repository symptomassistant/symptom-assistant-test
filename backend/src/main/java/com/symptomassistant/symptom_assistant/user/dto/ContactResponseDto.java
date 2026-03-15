package com.symptomassistant.symptom_assistant.user.dto;

import com.symptomassistant.symptom_assistant.user.entity.ContactType;

import java.io.Serializable;

public record ContactResponseDto(
        Long id,
        ContactType type,
        String value,
        Boolean isPrimary
) implements Serializable {}