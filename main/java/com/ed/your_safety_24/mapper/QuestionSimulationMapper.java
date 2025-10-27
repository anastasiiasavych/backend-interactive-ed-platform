package com.ed.your_safety_24.mapper;

import com.ed.your_safety_24.dto.question.QuestionSimulationDto;
import com.ed.your_safety_24.dto.question.QuestionStepDto;
import com.ed.your_safety_24.dto.question.QuestionActionDto;
import com.ed.your_safety_24.dto.question.QuestionOutcomeDto;
import com.ed.your_safety_24.entity.QuestionSimulation;
import com.ed.your_safety_24.entity.QuestionStep;
import com.ed.your_safety_24.entity.QuestionAction;
import com.ed.your_safety_24.entity.QuestionOutcome;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class QuestionSimulationMapper {

    public QuestionSimulation toEntity(QuestionSimulationDto dto) {
        if (dto == null)
            return null;
        QuestionSimulation entity = new QuestionSimulation();
        entity.setScenario(dto.getScenario());
        entity.setInitialSituation(dto.getInitialSituation());
        entity.setTimeLimit(dto.getTimeLimit());
        entity.setScoringSystem(dto.getScoringSystem());
        return entity;
    }

    public QuestionSimulationDto toDto(QuestionSimulation entity) {
        if (entity == null)
            return null;
        QuestionSimulationDto dto = new QuestionSimulationDto();
        dto.setScenario(entity.getScenario());
        dto.setInitialSituation(entity.getInitialSituation());
        dto.setTimeLimit(entity.getTimeLimit());
        dto.setScoringSystem(entity.getScoringSystem());
        return dto;
    }

    public QuestionStepDto toStepDto(QuestionStep entity) {
        if (entity == null)
            return null;
        QuestionStepDto dto = new QuestionStepDto();
        dto.setId(entity.getId());
        dto.setStepNumber(entity.getStepNumber());
        dto.setDescription(entity.getDescription());
        dto.setSituation(entity.getSituation());
        dto.setMaxPoints(entity.getMaxPoints());
        dto.setFeedback(entity.getFeedback());
        dto.setTimeLimit(entity.getTimeLimit());
        dto.setSuccessCondition(entity.getSuccessCondition());
        dto.setFailureCondition(entity.getFailureCondition());
        return dto;
    }

    public QuestionActionDto toActionDto(QuestionAction entity) {
        if (entity == null)
            return null;
        QuestionActionDto dto = new QuestionActionDto();
        dto.setId(entity.getId());
        dto.setDescription(entity.getDescription());
        dto.setPoints(entity.getPoints());
        dto.setFeedback(entity.getFeedback());
        dto.setPositive(entity.isPositive());
        dto.setRequiredEquipment(entity.getRequiredEquipment());
        dto.setSafetyPrecautions(entity.getSafetyPrecautions());
        dto.setNextStepCondition(entity.getNextStepCondition());
        dto.setOutcomeCondition(entity.getOutcomeCondition());
        return dto;
    }

    public QuestionOutcomeDto toOutcomeDto(QuestionOutcome entity) {
        if (entity == null)
            return null;
        QuestionOutcomeDto dto = new QuestionOutcomeDto();
        dto.setId(entity.getId());
        dto.setDescription(entity.getDescription());
        dto.setNextStepCondition(entity.getNextStepCondition());
        dto.setPoints(entity.getPoints());
        dto.setFeedback(entity.getFeedback());
        dto.setSeverityLevel(entity.getSeverityLevel());
        dto.setImpactDescription(entity.getImpactDescription());
        dto.setConsequences(entity.getConsequences());
        dto.setRecommendations(entity.getRecommendations());
        dto.setSafetyMeasures(entity.getSafetyMeasures());
        return dto;
    }
}

