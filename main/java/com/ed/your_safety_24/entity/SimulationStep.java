package com.ed.your_safety_24.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class SimulationStep {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "simulation_id")
    private Simulation simulation;

    private int stepNumber;
    private String situation; 
    private int maxPoints;

    @OneToMany(mappedBy = "step", cascade = CascadeType.ALL)
    private List<SimulationAction> possibleActions;

    @OneToMany(mappedBy = "step", cascade = CascadeType.ALL)
    private List<SimulationOutcome> possibleOutcomes;
}
