package com.ed.your_safety_24.repository;

import com.ed.your_safety_24.entity.EmergencyScenario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ScenarioRepository extends JpaRepository<EmergencyScenario, Long> {
}
