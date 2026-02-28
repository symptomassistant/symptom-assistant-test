package com.symptomassistant.symptom_assistant.symptom_analyzer.entity;

import com.symptomassistant.symptom_assistant.symptom_analyzer.dto.UrgencyStatus;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.time.OffsetDateTime;
import java.util.List;

@Entity
@Table(name = "assistant_messages")
@Getter
@Setter
@NoArgsConstructor
@RequiredArgsConstructor
public class AssistantMessage {
    @NonNull
    private List<String> possibleCauses;

    @NonNull
    private List<String> recommendations;

    @NonNull
    @Enumerated(EnumType.STRING)
    @JdbcTypeCode(SqlTypes.NAMED_ENUM)
    @Column(columnDefinition = "urgency")
    private UrgencyStatus urgency;

    private List<String> doctors;
}
