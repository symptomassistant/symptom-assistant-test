package com.symptomassistant.symptom_assistant.symptom_analyzer.repository;

import com.symptomassistant.symptom_assistant.symptom_analyzer.entity.Symptom;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface SymptomRepository extends JpaRepository<Symptom, Long> {
    @Query("SELECT s FROM Chat c JOIN c.symptoms s WHERE c.id = :chatId")
    List<Symptom> findAllByChatId(@Param("chatId") Long chatId);
}
