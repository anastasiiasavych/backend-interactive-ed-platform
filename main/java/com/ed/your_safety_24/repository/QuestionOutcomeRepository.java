package com.ed.your_safety_24.repository;

import com.ed.your_safety_24.entity.QuestionOutcome;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface QuestionOutcomeRepository extends JpaRepository<QuestionOutcome, Long> {
    List<QuestionOutcome> findByActionId(Long actionId);
}
