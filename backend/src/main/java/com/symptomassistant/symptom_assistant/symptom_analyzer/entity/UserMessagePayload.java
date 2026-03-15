package com.symptomassistant.symptom_assistant.symptom_analyzer.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "user_message_payload")
@Getter
@Setter
@NoArgsConstructor
public class UserMessagePayload {

    public UserMessagePayload(Message message, String content) {
        this.message = message;
        this.content = content;
    }

    @Id
    @JsonIgnore
    private Long messageId;

    @MapsId
    @OneToOne
    @JoinColumn(name = "message_id")
    @JsonIgnore
    private Message message;

    private String content;
}
