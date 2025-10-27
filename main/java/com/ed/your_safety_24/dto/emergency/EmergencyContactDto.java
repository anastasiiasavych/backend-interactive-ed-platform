package com.ed.your_safety_24.dto.emergency;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EmergencyContactDto {
    private Long id;
    private String name;
    private String role;        
    private String phone;       
    private String email;       
    private String description; 
}
