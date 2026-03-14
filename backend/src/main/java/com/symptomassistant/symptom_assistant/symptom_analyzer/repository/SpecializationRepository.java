package com.symptomassistant.symptom_assistant.symptom_analyzer.repository;

import com.symptomassistant.symptom_assistant.symptom_analyzer.entity.Specialization;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface SpecializationRepository extends JpaRepository<Specialization, Long> {

}
