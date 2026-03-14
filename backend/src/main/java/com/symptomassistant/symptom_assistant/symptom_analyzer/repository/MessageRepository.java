package com.symptomassistant.symptom_assistant.symptom_analyzer.repository;

import com.symptomassistant.symptom_assistant.symptom_analyzer.entity.Message;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface MessageRepository extends JpaRepository<Message, Long> {
//    @Query(
//            """
//            SELECT m
//            FROM Message m
//            LEFT JOIN FETCH m.userPayload
//            LEFT JOIN FETCH m.assistantPayload
//            WHERE m.chatId = :chatId
//            ORDER BY createdAt asc
//            """
//    )
//    List<Message> findAllByChatId(@Param("chatId") Long chatId, Pageable pageable);

    @EntityGraph(attributePaths = {"userPayload", "assistantPayload"})
    @Query("SELECT m FROM Message m WHERE m.chatId = :chatId")
    List<Message> findByChatId(@Param("chatId") Long chatId, Pageable pageable);
}
