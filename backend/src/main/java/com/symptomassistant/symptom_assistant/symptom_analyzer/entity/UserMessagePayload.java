package com.symptomassistant.symptom_assistant.symptom_analyzer.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.OffsetDateTime;

@Entity
@Table(name = "user_messages")
@Getter
@Setter
@NoArgsConstructor
@RequiredArgsConstructor
public class UserMessage {
    @NonNull
    private String content;
}
