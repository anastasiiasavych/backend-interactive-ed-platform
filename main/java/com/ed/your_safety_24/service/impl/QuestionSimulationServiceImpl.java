package com.ed.your_safety_24.service.impl;

import com.ed.your_safety_24.dto.question.QuestionSimulationDto;
import com.ed.your_safety_24.dto.question.QuestionStepDto;
import com.ed.your_safety_24.dto.question.QuestionActionDto;
import com.ed.your_safety_24.dto.question.QuestionOutcomeDto;
import com.ed.your_safety_24.dto.question.SimulationResultDto;
import com.ed.your_safety_24.service.question.QuestionSimulationService;
import com.ed.your_safety_24.mapper.QuestionSimulationMapper;
import com.ed.your_safety_24.repository.QuestionSimulationRepository;
import com.ed.your_safety_24.repository.QuestionStepRepository;
import com.ed.your_safety_24.repository.QuestionActionRepository;
import com.ed.your_safety_24.repository.QuestionOutcomeRepository;
import com.ed.your_safety_24.entity.QuestionSimulation;
import com.ed.your_safety_24.entity.QuestionStep;
import com.ed.your_safety_24.entity.QuestionAction;
import com.ed.your_safety_24.entity.QuestionOutcome;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import java.util.NoSuchElementException;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class QuestionSimulationServiceImpl implements QuestionSimulationService {

    private final QuestionSimulationRepository simulationRepository;
    private final QuestionStepRepository stepRepository;
    private final QuestionActionRepository actionRepository;
    private final QuestionOutcomeRepository outcomeRepository;
    private final QuestionSimulationMapper mapper;

    public QuestionSimulationServiceImpl(
            QuestionSimulationRepository simulationRepository,
            QuestionStepRepository stepRepository,
            QuestionActionRepository actionRepository,
            QuestionOutcomeRepository outcomeRepository,
            QuestionSimulationMapper mapper) {
        this.simulationRepository = simulationRepository;
        this.stepRepository = stepRepository;
        this.actionRepository = actionRepository;
        this.outcomeRepository = outcomeRepository;
        this.mapper = mapper;
    }

    @Override
    public QuestionSimulationDto createSimulation(QuestionSimulationDto simulationDto) {
        QuestionSimulation sim = mapper.toEntity(simulationDto);
        QuestionSimulation saved = simulationRepository.save(sim);
        return mapper.toDto(saved);
    }

    @Override
    public List<QuestionSimulationDto> createSimulations(List<QuestionSimulationDto> simulationDtos) {
        List<QuestionSimulation> entities = simulationDtos.stream()
                .map(mapper::toEntity)
                .collect(Collectors.toList());
        List<QuestionSimulation> saved = simulationRepository.saveAll(entities);
        return saved.stream()
                .map(mapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public QuestionSimulationDto createSimulationWithMedia(MultipartFile file, String type,
            QuestionSimulationDto simulationDto) throws IOException {
       
        return createSimulation(simulationDto);
    }

    @Override
    public List<QuestionSimulationDto> getAllSimulations() {
        return simulationRepository.findAll().stream()
                .map(mapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public QuestionSimulationDto getSimulationById(Long id) {
        QuestionSimulation sim = simulationRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Simulation not found: " + id));
    
        QuestionSimulationDto dto = mapper.toDto(sim);
       
        List<QuestionStep> steps = stepRepository.findBySimulationId(id);
        List<QuestionStepDto> stepDtos = steps.stream().map(step -> {
            QuestionStepDto sd = mapper.toStepDto(step);

            List<QuestionActionDto> actions = actionRepository.findByStepId(step.getId()).stream()
                    .map(mapper::toActionDto)
                    .collect(Collectors.toList());
            sd.setPossibleActions(actions);
            List<QuestionOutcomeDto> outs = actions.stream()
                    .flatMap(a -> outcomeRepository.findByActionId(a.getId()).stream())
                    .map(mapper::toOutcomeDto)
                    .collect(Collectors.toList());
            sd.setPossibleOutcomes(outs);
            return sd;
        }).collect(Collectors.toList());
        dto.setSteps(stepDtos);
        return dto;
    }

    @Override
    public List<QuestionSimulationDto> getSimulationsByScenario(String scenario) {
        return simulationRepository.findAll().stream()
                .filter(s -> s.getScenario().equalsIgnoreCase(scenario))
                .map(mapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<QuestionSimulationDto> getSimulationsByDifficulty(String difficulty) {
        return Collections.emptyList();
    }

    @Override
    public List<QuestionSimulationDto> searchSimulations(String query) {
        String q = query.toLowerCase();
        return simulationRepository.findAll().stream()
                .filter(s -> s.getScenario().toLowerCase().contains(q)
                        || s.getInitialSituation().toLowerCase().contains(q))
                .map(mapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public QuestionSimulationDto updateSimulation(Long id, QuestionSimulationDto simulationDto) {
        QuestionSimulation sim = simulationRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Simulation not found: " + id));
        sim.setScenario(simulationDto.getScenario());
        sim.setInitialSituation(simulationDto.getInitialSituation());
        sim.setTimeLimit(simulationDto.getTimeLimit());
        sim.setScoringSystem(simulationDto.getScoringSystem());
        QuestionSimulation updated = simulationRepository.save(sim);
        return mapper.toDto(updated);
    }

    @Override
    public void deleteSimulation(Long id) {
        simulationRepository.deleteById(id);
    }

    @Override
    public QuestionSimulationDto startSimulation(Long id) {
        QuestionSimulationDto sim = getSimulationById(id);
        List<QuestionStepDto> all = sim.getSteps();
        if (all.isEmpty())
            return sim;
        QuestionStepDto first = all.stream()
                .min((a, b) -> Integer.compare(a.getStepNumber(), b.getStepNumber()))
                .orElse(all.get(0));
        sim.setSteps(List.of(first));
        return sim;
    }

    @Override
    public QuestionStepDto proceedToStep(Long simulationId, Long stepId, QuestionActionDto action) {
        QuestionStep current = stepRepository.findById(stepId)
                .orElseThrow(() -> new NoSuchElementException("Step not found: " + stepId));
        int nextNum = current.getStepNumber() + 1;
        QuestionStep next = stepRepository.findBySimulationId(simulationId).stream()
                .filter(s -> s.getStepNumber() == nextNum)
                .findFirst()
                .orElseThrow(() -> new NoSuchElementException("Next step not found for simulation: " + simulationId));
        QuestionStepDto dto = mapper.toStepDto(next);
        List<QuestionActionDto> actions = actionRepository.findByStepId(next.getId()).stream()
                .map(mapper::toActionDto)
                .collect(Collectors.toList());
        dto.setPossibleActions(actions);
        List<QuestionOutcomeDto> outs = actions.stream()
                .flatMap(a -> outcomeRepository.findByActionId(a.getId()).stream())
                .map(mapper::toOutcomeDto)
                .collect(Collectors.toList());
        dto.setPossibleOutcomes(outs);
        return dto;
    }

    @Override
    public List<QuestionStepDto> getSimulationSteps(Long simulationId) {
        return stepRepository.findBySimulationId(simulationId).stream()
                .map(mapper::toStepDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<QuestionActionDto> getStepActions(Long stepId) {
        return actionRepository.findByStepId(stepId).stream()
                .map(mapper::toActionDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<QuestionOutcomeDto> getActionOutcomes(Long actionId) {
        return outcomeRepository.findByActionId(actionId).stream()
                .map(mapper::toOutcomeDto)
                .collect(Collectors.toList());
    }

    @Override
    public SimulationResultDto finishSimulation(Long simulationId, List<QuestionActionDto> selectedActions) {
        int totalPoints = selectedActions.stream().mapToInt(QuestionActionDto::getPoints).sum();
        int maxTotal = stepRepository.findBySimulationId(simulationId).stream()
                .mapToInt(QuestionStep::getMaxPoints).sum();
        boolean success = totalPoints >= (maxTotal / 2);
        String message = success ? "Simulation successful" : "Simulation failed";
        return new SimulationResultDto(totalPoints, success, message);
    }
}
