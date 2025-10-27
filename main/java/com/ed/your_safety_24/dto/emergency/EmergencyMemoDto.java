package com.ed.your_safety_24.dto.emergency;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.util.List;

import com.ed.your_safety_24.dto.emergency.EmergencyMediaDto;
import com.ed.your_safety_24.dto.emergency.EmergencyChecklistDto;
import com.ed.your_safety_24.dto.emergency.EmergencyContactDto;
import com.ed.your_safety_24.dto.emergency.EmergencyResourceDto;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EmergencyMemoDto {
    private Long id;
    private String title;
    private String description;
    private String situation;
    private String category;
    private String type; 
    private String priority;
    private List<String> tags;
    private List<String> relatedEquipment;
    private List<String> relatedDocuments;
    private List<EmergencyMediaDto> media;
    private List<EmergencyChecklistDto> checklists;
    private List<EmergencyContactDto> emergencyContacts;
    private List<EmergencyResourceDto> resources;
    private List<EmergencyMemoDto> relatedMemos;
    private Integer requiredModuleOrder; 
    private String status;
    private String language;
    private String location;
    private String notes;
    private Long courseId;
    private String courseName;
    private boolean isFavorited;

}
