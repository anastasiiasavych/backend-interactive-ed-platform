package com.ed.your_safety_24.repository;

import com.ed.your_safety_24.entity.QuestionSimulation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface QuestionSimulationRepository extends JpaRepository<QuestionSimulation, Long> {
}
