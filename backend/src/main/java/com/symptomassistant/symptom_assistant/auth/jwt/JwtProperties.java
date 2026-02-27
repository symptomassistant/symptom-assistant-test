package com.symptomassistant.symptom_assistant.auth.jwt;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "spring.jwt")
public record JwtProperties(
        String jwtSecret,
        Long accessExpiration,
        Long refreshExpiration
) {}