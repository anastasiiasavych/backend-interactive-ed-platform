package com.ed.your_safety_24.dto.simulation;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SimulationOutcomeDto {
    private String description;
    private String nextStepCondition;
    private int points;
}
