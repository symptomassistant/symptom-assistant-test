package com.symptomassistant.symptom_assistant.auth.dto;

import com.symptomassistant.symptom_assistant.user.entity.UserRole;

public record SignUpDto(
        String username,
        String password,
        UserRole role
) {}
