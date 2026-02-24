package com.symptomassistant.symptom_assistant.auth.dto;

import com.symptomassistant.symptom_assistant.user.entity.UserRole;

public record SignUpResponseDto (
        Long id,
        String username,
        UserRole role
) {}