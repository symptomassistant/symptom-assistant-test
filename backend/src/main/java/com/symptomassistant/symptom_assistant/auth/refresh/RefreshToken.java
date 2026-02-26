package com.symptomassistant.symptom_assistant.auth.refresh;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.OffsetDateTime;

@Entity
@Table(name = "refresh_tokens")
@Getter
@Setter
@NoArgsConstructor
@RequiredArgsConstructor
public class RefreshToken {
    @Id
    @NotNull
    @NonNull
    private String token;

    @NotNull
    @NonNull
    private OffsetDateTime expiresAt;

    @NotNull
    @NonNull
    private Long userId;
}
