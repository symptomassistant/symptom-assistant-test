package com.symptomassistant.symptom_assistant.user.repository;

import com.symptomassistant.symptom_assistant.user.entity.PatientProfile;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PatientProfileRepository extends JpaRepository<PatientProfile, Long> {
}
