package com.symptomassistant.symptom_assistant.user.dto;

import com.symptomassistant.symptom_assistant.symptom_analyzer.dto.Gender;
import jakarta.validation.constraints.Past;

import java.time.LocalDate;

public record PatientDto(
        String address,

        @Past
        LocalDate birthdate,

        Gender gender,
        String medicalHistory
) {}
