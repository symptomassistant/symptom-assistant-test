package com.symptomassistant.symptom_assistant.symptom_analyzer.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "contacts_message_payload")
@Getter
@Setter
@NoArgsConstructor
public class ContactsMessagePayload {

    public ContactsMessagePayload(
            Message message,
            Long doctorId,
            String content
    ) {
        this.message = message;
        this.doctorId = doctorId;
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

    @NotNull
    private Long doctorId;

    private String content;
}
