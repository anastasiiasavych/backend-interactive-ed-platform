package com.ed.your_safety_24.dto.simulation;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SimulationActionDto {
    private String description;
    private int points;
    private String feedback;
    private boolean isPositive;
}
