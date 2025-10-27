package com.ed.your_safety_24.dto;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.time.LocalDate;

@Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CertificateDto {

    private Long id;
    private String userName;        
    private String courseTitle;     
    private LocalDate issueDate;    
    private String certificateCode; 
    private byte[] pdfContent;     

}
