package com.symptomassistant.symptom_assistant.auth.dto;

public record Tokens(
        String access,
        String refresh,
        String csrf
) {}