package com.ed.your_safety_24.controller.user;

import com.ed.your_safety_24.dto.CourseResponseDto;
import com.ed.your_safety_24.dto.UserResponseDto;
import com.ed.your_safety_24.dto.user.UserProfileDto;
import com.ed.your_safety_24.service.user.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import java.util.List;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping("/profile")
    public ResponseEntity<UserProfileDto> getUserProfile() {
        return ResponseEntity.ok(userService.getCurrentUserProfile());
    }

    @GetMapping("/progress")
    public ResponseEntity<UserResponseDto> getUserProgress() {
        return ResponseEntity.ok(userService.getCurrentUserProgress());
    }

    @GetMapping("/courses")
    public ResponseEntity<List<CourseResponseDto>> getUserCourses() {
        return ResponseEntity.ok(userService.getCurrentUserCourses());
    }
}
