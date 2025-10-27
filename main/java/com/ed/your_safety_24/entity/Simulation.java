package com.ed.your_safety_24.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.util.List;

@Data
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
@Entity
@DiscriminatorValue("SIMULATION")
public class Simulation extends Content {
    
    @Column(columnDefinition = "TEXT")
    private String scenario; 
    
    @Column(columnDefinition = "TEXT")
    private String initialSituation; 
    
    @Column(columnDefinition = "TEXT")
    private String conclusion; 
    
    private int totalPoints;

    @OneToMany(mappedBy = "simulation", cascade = CascadeType.ALL)
    private List<SimulationStep> steps;

    @OneToMany(mappedBy = "simulation", cascade = CascadeType.ALL)
    private List<SimulationResult> possibleResults;

    @OneToMany(mappedBy = "simulation", cascade = CascadeType.ALL)
    private List<SimulationProgress> userProgress;

    public boolean isCompletedForUser(Long userId) {
        if (userProgress == null) return false;
        return userProgress.stream()
                .anyMatch(progress -> progress.getUser().getId().equals(userId) && progress.isCompleted());
    }

    public SimulationResult getResultForUser(Long userId) {
        if (userProgress == null) return null;
        return userProgress.stream()
                .filter(progress -> progress.getUser().getId().equals(userId))
                .findFirst()
                .map(SimulationProgress::getResult)
                .orElse(null);
    }
}
