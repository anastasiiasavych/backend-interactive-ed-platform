package com.ed.your_safety_24.dto.emergency;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EmergencyResourceDto {
    private Long id;
    private String name;
    private String url;
    private String type; 
    private String description;
}
