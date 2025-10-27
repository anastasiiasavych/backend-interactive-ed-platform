package com.ed.your_safety_24.service.user;

import com.ed.your_safety_24.dto.UserProgressDto;
import com.ed.your_safety_24.entity.*;
import com.ed.your_safety_24.exception.NotFoundException;
import com.ed.your_safety_24.mapper.UserProgressMapper;
import com.ed.your_safety_24.repository.CourseRepository;
import com.ed.your_safety_24.repository.UserProgressRepository;
import com.ed.your_safety_24.repository.UserRepository;
import com.ed.your_safety_24.security.SecurityUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class UserProgressService {

    private final UserProgressRepository progressRepository;
    private final UserRepository userRepository;
    private final CourseRepository courseRepository;
    private final UserProgressMapper progressMapper;

    public UserProgressDto getCourseProgress(Long courseId) {
        User user = getCurrentUser();
        return getCourseProgressForUser(courseId, user.getId());
    }

    public UserProgressDto getCourseProgressForUser(Long courseId, Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new NotFoundException("User not found"));
        return progressRepository.findByUserIdAndCourseId(userId, courseId)
                .map(progressMapper::toDto)
                .orElseGet(() -> createNewProgress(user, courseId));
    }

    @Transactional
    public UserProgressDto updateLessonProgress(Long lessonId, boolean completed) {

        // Логіка оновлення прогресу по уроку
        User user = getCurrentUser();
        UserProgress progress = progressRepository.findByUserId(user.getId())
                .orElseThrow(() -> new NotFoundException("Progress not found"));

        // Оновлення лічильників
        if (completed) {
            progress.setCompletedLessons(progress.getCompletedLessons() + 1);
        }
        progress.setLastAccessedDate(LocalDateTime.now());

        return progressMapper.toDto(progressRepository.save(progress));
    }

    @Transactional
    public UserProgressDto completeCourse(Long courseId) {
        UserProgress progress = progressRepository.findByUserIdAndCourseId(
                getCurrentUser().getId(), courseId)
                .orElseThrow(() -> new NotFoundException("Progress not found"));

        progress.setCompletedDate(LocalDateTime.now());
        return progressMapper.toDto(progressRepository.save(progress));
    }

    private User getCurrentUser() {
        String email = SecurityUtils.getCurrentUserEmail();
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new NotFoundException("User not found"));
    }

    private UserProgressDto createNewProgress(User user, Long courseId) {
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new NotFoundException("Course not found"));

        UserProgress progress = new UserProgress();
        progress.setUser(user);
        progress.setCourse(course);
        progress.setStartDate(LocalDateTime.now());

        return progressMapper.toDto(progressRepository.save(progress));
    }

}

