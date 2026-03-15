package com.symptomassistant.symptom_assistant.symptom_analyzer.repository;

import com.symptomassistant.symptom_assistant.symptom_analyzer.entity.Message;
import com.symptomassistant.symptom_assistant.symptom_analyzer.entity.MessageType;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Collection;
import java.util.List;

public interface MessageRepository extends JpaRepository<Message, Long> {

    @EntityGraph(attributePaths = {
            "userPayload",
            "assistantPayload"
    })
    @Query("SELECT m FROM Message m WHERE m.chatId = :chatId AND m.type IN :types")
    List<Message> findAssistantUserByChatId(
            @Param("chatId") Long chatId,
            @Param("types") Collection<MessageType> types,
            Pageable pageable
    );

    @EntityGraph(attributePaths = {
            "userPayload",
            "assistantPayload",
            "contactsPayload",
            "doctorSuggestionsPayload"
    })
    @Query("SELECT m FROM Message m WHERE m.chatId = :chatId")
    List<Message> findAllByChatId(@Param("chatId") Long chatId, Pageable pageable);
}
