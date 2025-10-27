package com.ed.your_safety_24.mapper;

import com.ed.your_safety_24.dto.ScenarioDto;
import com.ed.your_safety_24.dto.ScenarioRequest;
import com.ed.your_safety_24.entity.EmergencyScenario;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ScenarioMapper {
    @Mapping(target = "id", ignore = true)
    EmergencyScenario toEntity(ScenarioRequest request);

    ScenarioDto toDto(EmergencyScenario scenario);
}
