package com.ed.your_safety_24.repository;

import com.ed.your_safety_24.entity.QuestionAction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface QuestionActionRepository extends JpaRepository<QuestionAction, Long> {
    List<QuestionAction> findByStepId(Long stepId);
}
