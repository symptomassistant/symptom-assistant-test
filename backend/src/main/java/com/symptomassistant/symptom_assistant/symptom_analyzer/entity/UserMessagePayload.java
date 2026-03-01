package com.symptomassistant.symptom_assistant.symptom_analyzer.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "user_message_payload")
@Getter
@Setter
@NoArgsConstructor
@RequiredArgsConstructor
public class UserMessagePayload {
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
    private String content;
}
