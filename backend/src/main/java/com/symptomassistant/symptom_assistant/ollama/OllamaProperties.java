package com.symptomassistant.symptom_assistant.ollama;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "spring.ollama")
public record OllamaProperties(
        String url,
        String defaultModel,
        boolean defaultStream,
        String apiKey
) {}