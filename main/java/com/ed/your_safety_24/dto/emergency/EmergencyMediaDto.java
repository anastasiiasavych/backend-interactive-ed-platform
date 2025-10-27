package com.ed.your_safety_24.dto.emergency;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EmergencyMediaDto {
    private Long id;
    private String url;
    private String type;      
    private String caption;
    private String thumbnailUrl; 
}
