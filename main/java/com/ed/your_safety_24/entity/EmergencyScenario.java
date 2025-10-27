package com.ed.your_safety_24.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Table(name = "emergency_scenarios")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class EmergencyScenario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    private String title;

    @Lob
    private String description;

    @ElementCollection
    private List<String> correctActions; 

}
