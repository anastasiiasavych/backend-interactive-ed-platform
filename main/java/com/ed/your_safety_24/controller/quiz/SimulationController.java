package com.ed.your_safety_24.controller.quiz;

import com.ed.your_safety_24.dto.simulation.SimulationActionDto;
import com.ed.your_safety_24.dto.simulation.SimulationCreateDto;
import com.ed.your_safety_24.entity.Simulation;
import com.ed.your_safety_24.entity.SimulationResult;
import com.ed.your_safety_24.service.quiz.SimulationService;
import com.ed.your_safety_24.service.course.ModuleService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import com.ed.your_safety_24.security.AdminRequired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.NoSuchElementException;

/**
 * Контролер для роботи з симуляціями.
 * Надає API для створення, отримання та керування симуляціями.
 */
@RestController
@RequestMapping("/api/simulations")
@RequiredArgsConstructor
public class SimulationController {
    private final SimulationService simulationService;
    private final ModuleService moduleService;

    /**
     * Створює нову симуляцію.
     *
     * @param simulationDto DTO з даними для створення симуляції
     * @param moduleId      ідентифікатор модуля, до якого належить симуляція
     * @return створена симуляція
     */
    @PostMapping("/module/{moduleId}")
    @AdminRequired
    public ResponseEntity<Simulation> createSimulation(
            @PathVariable Long moduleId,
            @RequestBody SimulationCreateDto simulationDto) {
        com.ed.your_safety_24.entity.Module module = moduleService.findById(moduleId)
                .orElseThrow(() -> new NoSuchElementException("Module not found with id: " + moduleId));
        return ResponseEntity.ok(simulationService.createSimulation(simulationDto, module));
    }

    /**
     * Отримує всі симуляції.
     *
     * @return список усіх симуляцій
     */
    @GetMapping
    public ResponseEntity<List<Simulation>> getAllSimulations() {
        return ResponseEntity.ok(simulationService.getAllSimulations());
    }

    /**
     * Отримує симуляцію за ідентифікатором.
     *
     * @param id ідентифікатор симуляції
     * @return симуляція
     */
    @GetMapping("/{id}")
    public ResponseEntity<Simulation> getSimulation(@PathVariable Long id) {
        return ResponseEntity.ok(simulationService.getSimulation(id));
    }

    /**
     * Починає виконання симуляції.
     *
     * @param simulationId ідентифікатор симуляції
     * @return оновлена симуляція з початковим станом
     */
    @PostMapping("/{simulationId}/start")
    public ResponseEntity<Simulation> startSimulation(@PathVariable Long simulationId) {
        return ResponseEntity.ok(simulationService.startSimulation(simulationId));
    }

    /**
     * Виконує дію у симуляції.
     *
     * @param simulationId ідентифікатор симуляції
     * @param stepId       ідентифікатор кроку
     * @param actionDto    DTO з даними дії
     * @return оновлена симуляція з новим станом
     */
    @PostMapping("/{simulationId}/step/{stepId}/action")
    public ResponseEntity<Simulation> takeAction(
            @PathVariable Long simulationId,
            @PathVariable Long stepId,
            @RequestBody SimulationActionDto actionDto) {
        return ResponseEntity.ok(simulationService.takeAction(simulationId, stepId, actionDto));
    }

    /**
     * Отримує результат виконання симуляції.
     *
     * @param simulationId ідентифікатор симуляції
     * @return результат симуляції
     */
    @GetMapping("/{simulationId}/result")
    public ResponseEntity<SimulationResult> getSimulationResult(@PathVariable Long simulationId) {
        return ResponseEntity.ok(simulationService.getSimulationResult(simulationId));
    }
}
