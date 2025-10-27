package com.ed.your_safety_24.dto.user;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class UserUpdateDto {
    @NotBlank(message = "Ім'я обов'язкове для заповнення")
    private String firstName;
    
    @NotBlank(message = "Прізвище обов'язкове для заповнення")
    private String lastName;
    
    @Email(message = "Некоректний формат email")
    private String email;
    
    @Pattern(regexp = "^\\+?[0-9]{10,13}$", message = "Некоректний формат номеру телефону")
    private String phoneNumber;
    
    private String currentPassword;
    private String newPassword;
    private String avatarUrl;
}
