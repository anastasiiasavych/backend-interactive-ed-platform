package com.ed.your_safety_24.dto.emergency;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EmergencyChecklistDto {
    private Long id;
    private String title;
    private List<String> items;  
}
