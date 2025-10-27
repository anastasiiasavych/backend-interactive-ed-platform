package com.ed.your_safety_24.dto;

import com.ed.your_safety_24.enums.UserRole;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class UserResponseDto {

    private Long id;
    private String email;
    private String firstName;
    private String lastName;
    private UserRole role;
    private List<UserProgressDto> progress;
    private LocalDateTime createdAt;
    private LocalDateTime lastLogin;

    public UserResponseDto() {
    }

    public UserResponseDto(UserResponseDto other) {
        if (other != null) {
            this.id = other.getId();
            this.email = other.getEmail();
            this.firstName = other.getFirstName();
            this.lastName = other.getLastName();
            this.role = other.getRole();
            this.progress = other.getProgress();
            this.createdAt = other.getCreatedAt();
            this.lastLogin = other.getLastLogin();
        }
    }
}
