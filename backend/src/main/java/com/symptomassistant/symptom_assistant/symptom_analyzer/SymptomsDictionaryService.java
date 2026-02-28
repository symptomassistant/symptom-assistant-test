package com.symptomassistant.symptom_assistant.symptom_analyzer;

import com.symptomassistant.symptom_assistant.symptom_analyzer.entity.Symptom;
import com.symptomassistant.symptom_assistant.symptom_analyzer.repository.SymptomRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class SymptomsDictionaryService {
    private final SymptomRepository symptomRepository;
    private volatile Set<Symptom> symptoms;

    public SymptomsDictionaryService(
            SymptomRepository symptomRepository
    ) {
        this.symptomRepository = symptomRepository;
    }

    @PostConstruct
    public void init() {
        reload();
    }

    public synchronized void reload() {
        symptoms = new HashSet<>(symptomRepository.findAll());
    }

    public Set<Symptom> getAll() {
        return symptoms;
    }

    public String getSymptomsString() {
        return symptoms
                .stream()
                .map(s -> s.getId() + " - " + s.getName())
                .collect(Collectors.joining("\n"));
    }

    public Set<Long> getAllIds() {
        return symptoms
                .stream()
                .map(Symptom::getId)
                .collect(Collectors.toSet());
    }
}
