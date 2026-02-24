package com.symptomassistant.symptom_assistant.user.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
@RequiredArgsConstructor
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    @NonNull
    private String username;

    @NotNull
    @NonNull
    private String password;

    @NotNull
    @NonNull
    @Enumerated(EnumType.STRING)
    private UserRole role;
}
