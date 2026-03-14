package com.symptomassistant.symptom_assistant.user.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.symptomassistant.symptom_assistant.symptom_analyzer.dto.Gender;
import jakarta.persistence.*;
import lombok.*;

import java.time.OffsetDateTime;

@Entity
@Table(name = "patient_profile")
@Getter
@Setter
@NoArgsConstructor
@RequiredArgsConstructor
public class PatientProfile {
    @Id
    @JsonIgnore
    private Long userId;

    @NonNull
    @MapsId
    @OneToOne
    @JoinColumn(name = "user_id")
    @JsonIgnore
    private User user;

    private String address;
    private OffsetDateTime birthdate;
    private Gender gender;
    private String medicalHistory;
}
