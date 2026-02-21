package com.symptomassistant.symptom_assistant.symptom_analyzer;

import com.symptomassistant.symptom_assistant.ollama.OllamaService;
import org.springframework.stereotype.Service;

@Service
public class SymptomAnalyzerService {
    private final OllamaService ollamaService;

    public SymptomAnalyzerService(OllamaService ollamaService) {
        this.ollamaService = ollamaService;
    }

    public String getAnswer(String question) {
        return ollamaService.generate(question);
    }
}
