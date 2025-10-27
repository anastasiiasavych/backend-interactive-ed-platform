package com.ed.your_safety_24.repository;

import com.ed.your_safety_24.entity.Simulation;
import com.ed.your_safety_24.entity.SimulationProgress;
import com.ed.your_safety_24.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SimulationProgressRepository extends JpaRepository<SimulationProgress, Long> {
    
    Optional<SimulationProgress> findBySimulationAndUser(Simulation simulation, User user);
}
