package com.ed.your_safety_24.service.quiz;

import com.ed.your_safety_24.dto.ProgressDto;
import com.ed.your_safety_24.dto.ProgressUpdateDto;
import com.ed.your_safety_24.dto.UserProgressDto;
import com.ed.your_safety_24.entity.Course;
import com.ed.your_safety_24.entity.Progress;
import com.ed.your_safety_24.entity.User;
import com.ed.your_safety_24.mapper.ProgressMapper;
import com.ed.your_safety_24.service.user.UserService;
import com.ed.your_safety_24.repository.ProgressRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProgressService {

    private final ProgressRepository progressRepository;
    private final UserService userService;
    private final ProgressMapper progressMapper;

    @Transactional
    public ProgressDto updateProgress(Long userId, Long courseId, ProgressUpdateDto updateDto) {
        User user = userService.getUserById(userId);
        Progress progress = progressRepository.findByUserIdAndCourse_Id(userId, courseId)
                .orElseGet(() -> createNewProgress(user, courseId));
        progress.setLastAccessed(LocalDateTime.now());
        progress.setCompleted(updateDto.isCompleted());
        progress.setCurrentModule(updateDto.getCurrentModule());
        progress.setCurrentLesson(updateDto.getCurrentLesson());
        progress.setScore(updateDto.getScore());
        return progressMapper.toDto(progressRepository.save(progress));
    }

    @Transactional(readOnly = true)
    public List<ProgressDto> getUserProgress() {
        Long userId = getCurrentUserId();
        return progressRepository.findByUserId(userId)
                .stream()
                .map(progressMapper::toDto)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public ProgressDto getCourseProgress(Long courseId) {
        Long userId = getCurrentUserId();
        Progress progress = progressRepository.findByUserIdAndCourse_Id(userId, courseId)
                .orElseThrow(() -> new com.ed.your_safety_24.exception.ResourceNotFoundException(
                        "Progress not found for course: " + courseId));
        return progressMapper.toDto(progress);
    }

    @Transactional
    public void updateProgress(Long userId, UserProgressDto progress) {
        User user = userService.getUserById(userId);
        Long courseId = progress.getCourse().getId();

        Progress existingProgress = progressRepository.findByUserIdAndCourse_Id(userId, courseId)
                .orElseGet(() -> createNewProgress(user, courseId));

        existingProgress.setLastAccessed(progress.getLastAccessed());
        existingProgress.setCompleted(progress.isCompleted());

        List<Long> completedModules = new ArrayList<>();
        if (progress.getCompletedModules() != null) {
            completedModules.add(progress.getCompletedModules().longValue());
        }
        existingProgress.setCompletedModules(completedModules);

        progressRepository.save(existingProgress);
    }

    @Transactional
    public void updateProgress(ProgressDto progressDto) {
        Long userId = progressDto.getUserId();
        Long courseId = progressDto.getCourseId();

        Progress existingProgress = progressRepository.findByUserIdAndCourse_Id(userId, courseId)
                .orElseThrow(() -> new com.ed.your_safety_24.exception.ResourceNotFoundException(
                        "Progress not found for course: " + courseId));

        existingProgress.setLastAccessed(LocalDateTime.now());
        existingProgress.setCompleted(progressDto.getScore() != null && progressDto.getScore() >= 100);
        existingProgress.setCompletedModules(progressDto.getCompletedModules());
        existingProgress.setScore(progressDto.getScore());

        progressRepository.save(existingProgress);
    }

    @Transactional(readOnly = true)
    public List<ProgressDto> getCompletedCourses() {
        Long userId = getCurrentUserId();
        return progressRepository.findByUserIdAndCompletedTrue(userId)
                .stream()
                .map(progressMapper::toDto)
                .collect(Collectors.toList());
    }

    private Progress createNewProgress(User user, Long courseId) {
        Progress progress = new Progress();
        progress.setUser(user);
        progress.setCourseId(courseId);
        progress.setLastAccessed(LocalDateTime.now());
        progress.setCompleted(false);
        progress.setCompletedModules(new ArrayList<>());
        return progress;
    }

    private Progress createNewProgress(User user, Course course) {
        Progress progress = new Progress();
        progress.setUser(user);
        progress.setCourse(course);
        progress.setLastAccessed(LocalDateTime.now());
        progress.setCompleted(false);
        progress.setCompletedModules(new ArrayList<>());
        return progress;
    }

    private Long getCurrentUserId() {
        return Long.parseLong(SecurityContextHolder.getContext().getAuthentication().getName());
    }
}
