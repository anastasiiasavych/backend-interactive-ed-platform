package com.ed.your_safety_24.dto.simulation;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SimulationResultDto {
    private String title;
    private String description;
    private String feedback;
    private int minPoints;
    private int maxPoints;
    private String recommendation;
}
