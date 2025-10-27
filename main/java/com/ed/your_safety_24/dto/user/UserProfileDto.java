package com.ed.your_safety_24.dto.user;

import com.ed.your_safety_24.dto.UserProgressDto;
import com.ed.your_safety_24.dto.course.CourseDto;
import lombok.Data;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class UserProfileDto {
    private Long id;
    private String email;
    private String firstName;
    private String lastName;
    private String role;
    private String avatarUrl;
    private String phoneNumber;
    private LocalDateTime registrationDate;
    private List<UserProgressDto> progress;
    private Integer completedCourses;
    private Integer coursesInProgress;
    private Double overallProgress;
    private List<CourseDto> courses;
    private LocalDateTime lastLogin;
}
