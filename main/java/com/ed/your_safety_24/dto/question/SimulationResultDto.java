package com.ed.your_safety_24.dto.question;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SimulationResultDto {
    private int totalPoints;
    private boolean success;
    private String message;
}
