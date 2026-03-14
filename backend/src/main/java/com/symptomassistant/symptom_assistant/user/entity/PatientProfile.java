package com.symptomassistant.symptom_assistant.user.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.symptomassistant.symptom_assistant.symptom_analyzer.dto.Gender;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.time.LocalDate;

@Entity
@Table(name = "patient_profile")
@Getter
@Setter
@NoArgsConstructor
@RequiredArgsConstructor
public class PatientProfile {
    @NonNull
    @Id
    @JsonIgnore
    private Long userId;

    @MapsId
    @OneToOne
    @JoinColumn(name = "user_id")
    @JsonIgnore
    private User user;

    @NonNull
    private String address;
    @NonNull
    private LocalDate birthdate;

    @NonNull
    @Enumerated(EnumType.STRING)
    @JdbcTypeCode(SqlTypes.NAMED_ENUM)
    private Gender gender;

    @NonNull
    private String medicalHistory;
}
