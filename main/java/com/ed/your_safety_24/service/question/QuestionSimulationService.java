package com.ed.your_safety_24.service.question;

import com.ed.your_safety_24.dto.question.QuestionSimulationDto;
import com.ed.your_safety_24.dto.question.QuestionStepDto;
import com.ed.your_safety_24.dto.question.QuestionActionDto;
import com.ed.your_safety_24.dto.question.QuestionOutcomeDto;
import com.ed.your_safety_24.dto.question.SimulationResultDto;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

public interface QuestionSimulationService {
    QuestionSimulationDto createSimulation(QuestionSimulationDto simulationDto);

    List<QuestionSimulationDto> createSimulations(List<QuestionSimulationDto> simulationDtos);

    QuestionSimulationDto createSimulationWithMedia(MultipartFile file, String type,
            QuestionSimulationDto simulationDto) throws IOException;

    List<QuestionSimulationDto> getAllSimulations();

    QuestionSimulationDto getSimulationById(Long id);

    List<QuestionSimulationDto> getSimulationsByScenario(String scenario);

    List<QuestionSimulationDto> getSimulationsByDifficulty(String difficulty);

    List<QuestionSimulationDto> searchSimulations(String query);

    List<QuestionStepDto> getSimulationSteps(Long simulationId);

    List<QuestionActionDto> getStepActions(Long stepId);

    List<QuestionOutcomeDto> getActionOutcomes(Long actionId);

    QuestionSimulationDto updateSimulation(Long id, QuestionSimulationDto simulationDto);

    void deleteSimulation(Long id);

    QuestionSimulationDto startSimulation(Long id);

    QuestionStepDto proceedToStep(Long simulationId, Long stepId, QuestionActionDto action);

    SimulationResultDto finishSimulation(Long simulationId, List<QuestionActionDto> selectedActions);
}

