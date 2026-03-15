package com.symptomassistant.symptom_assistant.symptom_analyzer.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.OffsetDateTime;

@Entity
@Table(name = "contacts_messages")
@Getter
@Setter
@NoArgsConstructor
public class ContactsMessage {

    public ContactsMessage(
            Long chatId,
            Long doctorId,
            String content
    ) {
        this.chatId = chatId;
        this.doctorId = doctorId;
        this.content = content;
        this.createdAt = OffsetDateTime.now();
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    private Long chatId;

    @NotNull
    private Long doctorId;

    private String content;

    @NotNull
    private OffsetDateTime createdAt;
}
