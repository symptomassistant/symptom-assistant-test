package com.symptomassistant.symptom_assistant.user.dto;

import com.symptomassistant.symptom_assistant.user.entity.UserRole;

public record UserDto(
        Long id,
        String username,
        UserRole role
) {}