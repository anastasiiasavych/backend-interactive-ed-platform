package com.ed.your_safety_24.repository;

import com.ed.your_safety_24.entity.QuestionInteractiveElement;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface QuestionInteractiveElementRepository extends JpaRepository<QuestionInteractiveElement, Long> {
    List<QuestionInteractiveElement> findByQuestionId(Long questionId);
    List<QuestionInteractiveElement> findByType(String type);
    List<QuestionInteractiveElement> findByDescriptionContainingIgnoreCase(String description);
}
