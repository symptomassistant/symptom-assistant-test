package com.symptomassistant.symptom_assistant.user.repository;

import com.symptomassistant.symptom_assistant.user.entity.DoctorProfile;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DoctorProfileRepository extends JpaRepository<DoctorProfile, Long> {

}
