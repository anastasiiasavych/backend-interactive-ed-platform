package com.ed.your_safety_24.repository;

import com.ed.your_safety_24.entity.QuestionStep;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface QuestionStepRepository extends JpaRepository<QuestionStep, Long> {
    List<QuestionStep> findBySimulationId(Long simulationId);
}
