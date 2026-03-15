package com.symptomassistant.symptom_assistant.user.repository;

import com.symptomassistant.symptom_assistant.user.entity.UserContact;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ContactRepository extends JpaRepository<UserContact, Long> {

}
