package com.symptomassistant.symptom_assistant.user.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.symptomassistant.symptom_assistant.symptom_analyzer.entity.Specialization;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.Set;

@Entity
@Table(name = "doctor_profile")
@Getter
@Setter
@NoArgsConstructor
@RequiredArgsConstructor
public class DoctorProfile {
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
    private String education;
    @NonNull
    private String description;
    @NonNull
    private LocalDate practiceStartDate;
    @NonNull
    private String license;
    @NonNull
    private LocalDate licenseIssueDate;
    @NonNull
    private LocalDate licenseExpiryDate;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
            name = "doctors_specializations",
            joinColumns = @JoinColumn(name = "doctor_id"),
            inverseJoinColumns = @JoinColumn(name = "specialization_id")
    )
    private Set<Specialization> specializations;
}
