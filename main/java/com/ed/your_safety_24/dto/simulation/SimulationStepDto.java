package com.ed.your_safety_24.dto.simulation;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.util.List;
import com.ed.your_safety_24.dto.simulation.SimulationActionDto;
import com.ed.your_safety_24.dto.simulation.SimulationOutcomeDto;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SimulationStepDto {
    private String situation;
    private int maxPoints;
    private List<SimulationActionDto> possibleActions;
    private List<SimulationOutcomeDto> possibleOutcomes;
}
