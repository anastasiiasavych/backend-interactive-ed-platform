package com.ed.your_safety_24.dto.simulation;

import com.ed.your_safety_24.enums.ContentStatus;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SimulationCreateDto {
    
    private String title;
    private String description;
    private String contentText;
    private Integer durationMinutes = 30; 
    private Integer passingScore = 70; 
    private ContentStatus status = ContentStatus.DRAFT; 
    
    
    private String scenario;
    private String initialSituation;
    private String conclusion;
    private int totalPoints = 100; 
    
    
    private List<SimulationStepDto> steps;
    private List<SimulationResultDto> possibleResults;
}
