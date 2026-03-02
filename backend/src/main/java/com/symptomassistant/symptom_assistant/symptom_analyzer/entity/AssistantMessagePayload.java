package com.symptomassistant.symptom_assistant.symptom_analyzer.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.symptomassistant.symptom_assistant.symptom_analyzer.dto.UrgencyStatus;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.util.List;

@Entity
@Table(name = "assistant_message_payload")
@Getter
@Setter
@NoArgsConstructor
@RequiredArgsConstructor
public class AssistantMessagePayload {
    @Id
    @JsonIgnore
    private Long messageId;

    @NonNull
    @MapsId
    @OneToOne
    @JoinColumn(name = "message_id")
    @JsonIgnore
    private Message message;

    @NonNull
    private List<String> possibleCauses;

    @NonNull
    private List<String> recommendations;

    @NonNull
    @Enumerated(EnumType.STRING)
    @JdbcTypeCode(SqlTypes.NAMED_ENUM)
    @Column(columnDefinition = "urgency")
    private UrgencyStatus urgency;

    @NonNull
    private List<String> doctors;
}
