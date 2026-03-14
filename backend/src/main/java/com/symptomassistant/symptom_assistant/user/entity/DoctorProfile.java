package com.symptomassistant.symptom_assistant.user.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.symptomassistant.symptom_assistant.symptom_analyzer.entity.Specialization;
import jakarta.persistence.*;
import lombok.*;

import java.time.OffsetDateTime;
import java.util.Set;

@Entity
@Table(name = "doctor_profile")
@Getter
@Setter
@NoArgsConstructor
@RequiredArgsConstructor
public class DoctorProfile {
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
    private String education;
    private String description;
    private OffsetDateTime practiceStartDate;
    private String license;
    private OffsetDateTime licenseIssueDate;
    private OffsetDateTime licenseExpiryDate;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
            name = "doctors_specializations",
            joinColumns = @JoinColumn(name = "doctor_id"),
            inverseJoinColumns = @JoinColumn(name = "specialization_id")
    )
    private Set<Specialization> specializations;
}
