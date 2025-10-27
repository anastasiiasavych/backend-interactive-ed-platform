package com.ed.your_safety_24.service.user;

import com.ed.your_safety_24.dto.UserResponseDto;
import com.ed.your_safety_24.dto.user.UserProfileDto;
import com.ed.your_safety_24.dto.user.UserRegistrationDto;
import com.ed.your_safety_24.dto.user.UserUpdateDto;
import com.ed.your_safety_24.dto.CourseResponseDto;
import com.ed.your_safety_24.entity.User;
import java.io.IOException;
import java.util.List;
import org.springframework.web.multipart.MultipartFile;

public interface UserService {
    // Реєстрація нового користувача
    UserResponseDto registerUser(UserRegistrationDto registrationDto);

    // Отримати профіль користувача
    UserProfileDto getUserProfile(Long userId);

    // Отримання профілю поточного користувача
    UserProfileDto getCurrentUserProfile();

    // Отримання прогресу поточного користувача
    UserResponseDto getCurrentUserProgress();

    // Оновлення даних користувача
    UserProfileDto updateCurrentUser(UserUpdateDto dto);

    // Отримання користувача за ID
    User getUserById(Long userId);

    // Отримання списку курсів поточного користувача
    List<CourseResponseDto> getCurrentUserCourses();

    // Завантаження аватара користувача
    String uploadAvatar(MultipartFile file) throws IOException;

    // Отримання загальної кількості користувачів
    Long getTotalUsers();
}

