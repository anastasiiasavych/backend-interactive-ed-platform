package com.ed.your_safety_24.dto;

import lombok.Data;

@Data
public class UserUpdateDto {
    private String firstName;
    private String lastName;
    private String currentPassword;
    private String newPassword;
}
