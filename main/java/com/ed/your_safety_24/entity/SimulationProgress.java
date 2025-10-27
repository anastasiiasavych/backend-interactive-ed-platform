package com.ed.your_safety_24.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import com.ed.your_safety_24.entity.User;
import com.ed.your_safety_24.entity.SimulationResult;
import com.ed.your_safety_24.entity.Simulation;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class SimulationProgress {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "simulation_id")
    private Simulation simulation;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    private double progress;    
    private boolean completed;
    private String currentStep;
    private String status;      
    private long timeSpentMs;    

    @ManyToOne
    @JoinColumn(name = "result_id")
    private SimulationResult result;

    public SimulationResult getResult() {
        return result;
    }
}
