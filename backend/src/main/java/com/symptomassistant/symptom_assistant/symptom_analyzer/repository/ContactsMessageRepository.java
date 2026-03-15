package com.symptomassistant.symptom_assistant.symptom_analyzer.repository;

import com.symptomassistant.symptom_assistant.symptom_analyzer.entity.ContactsMessage;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ContactsMessageRepository extends JpaRepository<ContactsMessage, Long> {
}