package com.ed.your_safety_24.dto;

import com.ed.your_safety_24.enums.UserRole;
import lombok.Data;

@Data
public class AuthResponseDto {
    private String token;
    private UserResponseDto user;

    public AuthResponseDto() {
    }

    public AuthResponseDto(String token, UserResponseDto user) {
        this.token = token;
        this.user = user;
    }
}
