package com.ed.your_safety_24.service.impl;

import com.ed.your_safety_24.dto.simulation.SimulationActionDto;
import com.ed.your_safety_24.dto.simulation.SimulationCreateDto;
import com.ed.your_safety_24.dto.simulation.SimulationOutcomeDto;
import com.ed.your_safety_24.dto.simulation.SimulationResultDto;
import com.ed.your_safety_24.dto.simulation.SimulationStepDto;
import com.ed.your_safety_24.entity.Simulation;
import com.ed.your_safety_24.entity.SimulationStep;
import com.ed.your_safety_24.entity.SimulationAction;
import com.ed.your_safety_24.entity.SimulationOutcome;
import com.ed.your_safety_24.entity.SimulationResult;
import com.ed.your_safety_24.entity.SimulationProgress;
import com.ed.your_safety_24.entity.User;
import com.ed.your_safety_24.enums.ContentStatus;
import com.ed.your_safety_24.repository.SimulationProgressRepository;
import com.ed.your_safety_24.repository.SimulationRepository;
import com.ed.your_safety_24.repository.UserRepository;
import com.ed.your_safety_24.service.quiz.SimulationService;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

/**
 * Реалізація сервісу для роботи з симуляціями.
 * Надає методи для створення, отримання та керування симуляціями.
 */
@Service
@Transactional(readOnly = true)
public class SimulationServiceImpl implements SimulationService {

    private final SimulationRepository simulationRepository;
    private final SimulationProgressRepository progressRepository;
    private final UserRepository userRepository;

    public SimulationServiceImpl(SimulationRepository simulationRepository,
            SimulationProgressRepository progressRepository,
            UserRepository userRepository) {
        this.simulationRepository = simulationRepository;
        this.progressRepository = progressRepository;
        this.userRepository = userRepository;
    }

    @Override
    @Transactional
    public Simulation createSimulation(SimulationCreateDto dto, com.ed.your_safety_24.entity.Module module) {
        // Створюємо нову симуляцію на основі DTO
        Simulation simulation = new Simulation();

        // Встановлюємо загальні поля з Content
        simulation.setTitle(dto.getTitle());
        simulation.setDescription(dto.getDescription());
        simulation.setContentText(dto.getScenario());
        simulation.setDurationMinutes(dto.getDurationMinutes());
        simulation.setPassingScore(dto.getPassingScore());
        simulation.setStatus(ContentStatus.PUBLISHED);
        simulation.setModule(module);

        // Встановлюємо специфічні для симуляції поля
        simulation.setScenario(dto.getScenario());
        simulation.setInitialSituation(dto.getInitialSituation());
        simulation.setConclusion(dto.getConclusion());
        simulation.setTotalPoints(dto.getTotalPoints());
        List<SimulationStep> steps = new ArrayList<>();
        int index = 1;
        for (SimulationStepDto stepDto : dto.getSteps()) {
            SimulationStep step = new SimulationStep();
            step.setSimulation(simulation);
            step.setStepNumber(index++);
            step.setSituation(stepDto.getSituation());
            step.setMaxPoints(stepDto.getMaxPoints());
            List<SimulationAction> actions = new ArrayList<>();
            for (SimulationActionDto actDto : stepDto.getPossibleActions()) {
                SimulationAction action = new SimulationAction();
                action.setStep(step);
                action.setDescription(actDto.getDescription());
                action.setPoints(actDto.getPoints());
                action.setFeedback(actDto.getFeedback());
                action.setPositive(actDto.isPositive());
                actions.add(action);
            }
            step.setPossibleActions(actions);
            List<SimulationOutcome> outcomes = new ArrayList<>();
            for (SimulationOutcomeDto outDto : stepDto.getPossibleOutcomes()) {
                SimulationOutcome outcome = new SimulationOutcome();
                outcome.setStep(step);
                outcome.setDescription(outDto.getDescription());
                outcome.setNextStepCondition(outDto.getNextStepCondition());
                outcome.setPoints(outDto.getPoints());
                outcomes.add(outcome);
            }
            step.setPossibleOutcomes(outcomes);
            steps.add(step);
        }
        simulation.setSteps(steps);
        List<SimulationResult> results = new ArrayList<>();
        for (SimulationResultDto resDto : dto.getPossibleResults()) {
            SimulationResult res = new SimulationResult();
            res.setSimulation(simulation);
            res.setTitle(resDto.getTitle());
            res.setDescription(resDto.getDescription());
            res.setFeedback(resDto.getFeedback());
            res.setMinPoints(resDto.getMinPoints());
            res.setMaxPoints(resDto.getMaxPoints());
            res.setRecommendation(resDto.getRecommendation());
            results.add(res);
        }
        simulation.setPossibleResults(results);
        return simulationRepository.save(simulation);
    }

    @Override
    public List<Simulation> getAllSimulations() {
        // Отримуємо всі опубліковані симуляції
        return simulationRepository.findAll().stream()
                .filter(sim -> sim.getStatus() == ContentStatus.PUBLISHED)
                .toList();
    }

    @Override
    public Simulation getSimulation(Long id) {
        // Отримуємо симуляцію за ID, перевіряючи, що вона опублікована
        return simulationRepository.findById(id)
                .filter(sim -> sim.getStatus() == ContentStatus.PUBLISHED)
                .orElseThrow(() -> new NoSuchElementException("Published simulation not found with id: " + id));
    }

    @Override
    @Transactional
    public Simulation startSimulation(Long id) {
        // Отримуємо симуляцію за ID
        Simulation simulation = getSimulation(id);

        // Отримуємо поточного користувача
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = auth.getName();
        User user = userRepository.findByEmail(username)
                .orElseThrow(() -> new NoSuchElementException("User not found with email: " + username));

        // Перевіряємо, чи існує вже прогрес для цієї симуляції
        SimulationProgress existingProgress = progressRepository.findBySimulationAndUser(simulation, user)
                .orElse(null);

        SimulationProgress progress;
        if (existingProgress != null) {
            // Якщо існує, оновлюємо його
            progress = existingProgress;
            progress.setProgress(0.0);
            progress.setCompleted(false);
            progress.setStatus("IN_PROGRESS");
            progress.setCurrentStep("1");
            progress.setTimeSpentMs(0L);
        } else {
            // Якщо не існує, створюємо новий прогрес
            progress = new SimulationProgress();
            progress.setSimulation(simulation);
            progress.setUser(user);
            progress.setProgress(0.0);
            progress.setCompleted(false);
            progress.setStatus("IN_PROGRESS");
            progress.setCurrentStep("1");
            progress.setTimeSpentMs(0L);
        }

        progressRepository.save(progress);
        return simulation;
    }

    @Override
    public Simulation takeAction(Long simulationId, Long stepId, SimulationActionDto actionDto) {
        Simulation sim = getSimulation(simulationId);
        // find step
        SimulationStep step = sim.getSteps().stream()
                .filter(s -> s.getStepNumber() == stepId.intValue())
                .findFirst()
                .orElseThrow(() -> new com.ed.your_safety_24.exception.ResourceNotFoundException(
                        "Step not found: " + stepId));
        int actionPoints = actionDto.getPoints();
        // find matching outcome
        int outcomePoints = step.getPossibleOutcomes().stream()
                .filter(o -> (o.getPoints() > 0) == actionDto.isPositive())
                .map(SimulationOutcome::getPoints)
                .findFirst().orElse(0);
        // update totalPoints and conclusion
        sim.setTotalPoints(sim.getTotalPoints() + actionPoints + outcomePoints);
        sim.setConclusion("After step " + stepId + ": " + actionDto.getFeedback());
        // record user progress
        SimulationProgress prog = new SimulationProgress();
        prog.setSimulation(sim);
        int totalSteps = sim.getSteps().size();
        double pct = (double) stepId / totalSteps;
        prog.setProgress(pct);
        prog.setCompleted(stepId.intValue() == totalSteps);
        prog.setCurrentStep(step.getSituation());
        prog.setStatus(prog.isCompleted() ? "COMPLETED" : "IN_PROGRESS");
        prog.setTimeSpentMs(0L);
        prog.setResult(getSimulationResult(simulationId));
        // fetch authenticated user
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String email = auth.getName();
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new com.ed.your_safety_24.exception.ResourceNotFoundException(
                        "User not found: " + email));
        prog.setUser(user);
        progressRepository.save(prog);
        sim.getUserProgress().add(prog);
        return sim;
    }

    @Override
    public SimulationResult getSimulationResult(Long simulationId) {
        Simulation sim = getSimulation(simulationId);
        List<SimulationResult> results = sim.getPossibleResults();
        int currentPoints = sim.getTotalPoints();
        return results.stream()
                .filter(r -> currentPoints >= r.getMinPoints() && currentPoints <= r.getMaxPoints())
                .findFirst().orElse(null);
    }
}
