package com.ed.your_safety_24.service.quiz;

import com.ed.your_safety_24.dto.simulation.SimulationActionDto;
import com.ed.your_safety_24.dto.simulation.SimulationCreateDto;
import com.ed.your_safety_24.entity.Simulation;
import com.ed.your_safety_24.entity.SimulationResult;
import com.ed.your_safety_24.entity.Module;
import java.util.List;

/**
 * Сервіс для роботи з симуляціями.
 * Надає методи для створення, отримання та керування симуляціями.
 */
public interface SimulationService {
    Simulation createSimulation(SimulationCreateDto dto, Module module);

    List<Simulation> getAllSimulations();

    Simulation getSimulation(Long id);

    Simulation startSimulation(Long id);

    Simulation takeAction(Long simulationId, Long stepId, SimulationActionDto actionDto);

    SimulationResult getSimulationResult(Long simulationId);
}

