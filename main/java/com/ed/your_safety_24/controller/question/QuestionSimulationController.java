package com.ed.your_safety_24.controller.question;

import com.ed.your_safety_24.dto.question.QuestionSimulationDto;
import com.ed.your_safety_24.dto.question.QuestionStepDto;
import com.ed.your_safety_24.dto.question.QuestionActionDto;
import com.ed.your_safety_24.dto.question.QuestionOutcomeDto;
import com.ed.your_safety_24.service.question.QuestionSimulationService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import com.ed.your_safety_24.security.AdminRequired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.util.List;
import java.io.IOException;

@RestController
@RequestMapping("/api/question-simulations")
public class QuestionSimulationController {

    private final QuestionSimulationService simulationService;

    public QuestionSimulationController(QuestionSimulationService simulationService) {
        this.simulationService = simulationService;
    }

    @PostMapping
    @AdminRequired
    public ResponseEntity<QuestionSimulationDto> createSimulation(@RequestBody QuestionSimulationDto simulationDto) {
        QuestionSimulationDto createdSimulation = simulationService.createSimulation(simulationDto);
        return new ResponseEntity<>(createdSimulation, HttpStatus.CREATED);
    }

    @PostMapping("/bulk")
    @AdminRequired
    public ResponseEntity<List<QuestionSimulationDto>> createSimulations(
            @RequestBody List<QuestionSimulationDto> simulationDtos) {
        List<QuestionSimulationDto> createdSimulations = simulationService.createSimulations(simulationDtos);
        return new ResponseEntity<>(createdSimulations, HttpStatus.CREATED);
    }

    @PostMapping("/media")
    @AdminRequired
    public ResponseEntity<QuestionSimulationDto> createSimulationWithMedia(
            @RequestParam("file") MultipartFile file,
            @RequestParam("type") String type,
            @RequestParam("simulation") QuestionSimulationDto simulationDto) throws IOException {
        QuestionSimulationDto createdSimulation = simulationService.createSimulationWithMedia(file, type,
                simulationDto);
        return new ResponseEntity<>(createdSimulation, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<QuestionSimulationDto>> getAllSimulations() {
        List<QuestionSimulationDto> simulations = simulationService.getAllSimulations();
        return ResponseEntity.ok(simulations);
    }

    @GetMapping("/{id}")
    public ResponseEntity<QuestionSimulationDto> getSimulationById(@PathVariable Long id) {
        QuestionSimulationDto simulation = simulationService.getSimulationById(id);
        return ResponseEntity.ok(simulation);
    }

    @GetMapping("/by-scenario/{scenario}")
    public ResponseEntity<List<QuestionSimulationDto>> getSimulationsByScenario(@PathVariable String scenario) {
        List<QuestionSimulationDto> simulations = simulationService.getSimulationsByScenario(scenario);
        return ResponseEntity.ok(simulations);
    }

    @GetMapping("/by-difficulty/{difficulty}")
    public ResponseEntity<List<QuestionSimulationDto>> getSimulationsByDifficulty(@PathVariable String difficulty) {
        List<QuestionSimulationDto> simulations = simulationService.getSimulationsByDifficulty(difficulty);
        return ResponseEntity.ok(simulations);
    }

    @GetMapping("/search")
    public ResponseEntity<List<QuestionSimulationDto>> searchSimulations(@RequestParam String query) {
        List<QuestionSimulationDto> simulations = simulationService.searchSimulations(query);
        return ResponseEntity.ok(simulations);
    }

    @GetMapping("/steps/{simulationId}")
    public ResponseEntity<List<QuestionStepDto>> getSimulationSteps(@PathVariable Long simulationId) {
        List<QuestionStepDto> steps = simulationService.getSimulationSteps(simulationId);
        return ResponseEntity.ok(steps);
    }

    @GetMapping("/actions/{stepId}")
    public ResponseEntity<List<QuestionActionDto>> getStepActions(@PathVariable Long stepId) {
        List<QuestionActionDto> actions = simulationService.getStepActions(stepId);
        return ResponseEntity.ok(actions);
    }

    @GetMapping("/outcomes/{actionId}")
    public ResponseEntity<List<QuestionOutcomeDto>> getActionOutcomes(@PathVariable Long actionId) {
        List<QuestionOutcomeDto> outcomes = simulationService.getActionOutcomes(actionId);
        return ResponseEntity.ok(outcomes);
    }

    @PutMapping("/{id}")
    @AdminRequired
    public ResponseEntity<QuestionSimulationDto> updateSimulation(@PathVariable Long id,
            @RequestBody QuestionSimulationDto simulationDto) {
        QuestionSimulationDto updatedSimulation = simulationService.updateSimulation(id, simulationDto);
        return ResponseEntity.ok(updatedSimulation);
    }

    @DeleteMapping("/{id}")
    @AdminRequired
    public ResponseEntity<Void> deleteSimulation(@PathVariable Long id) {
        simulationService.deleteSimulation(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/start/{id}")
    public ResponseEntity<QuestionSimulationDto> startSimulation(@PathVariable Long id) {
        QuestionSimulationDto startedSimulation = simulationService.startSimulation(id);
        return ResponseEntity.ok(startedSimulation);
    }

    @PostMapping("/step/{simulationId}/{stepId}")
    public ResponseEntity<QuestionStepDto> proceedToStep(
            @PathVariable Long simulationId,
            @PathVariable Long stepId,
            @RequestBody QuestionActionDto action) {
        QuestionStepDto step = simulationService.proceedToStep(simulationId, stepId, action);
        return ResponseEntity.ok(step);
    }
}
