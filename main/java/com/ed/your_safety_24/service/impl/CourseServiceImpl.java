package com.ed.your_safety_24.service.impl;

import com.ed.your_safety_24.dto.course.CourseCreateDto;
import com.ed.your_safety_24.dto.course.CourseDetailsDto;
import com.ed.your_safety_24.dto.course.CourseResponse;
import com.ed.your_safety_24.dto.course.CourseShortInfoDto;
import com.ed.your_safety_24.dto.module.ModuleDto;
import com.ed.your_safety_24.dto.UserProgressDto;
import com.ed.your_safety_24.entity.Course;
import com.ed.your_safety_24.enums.CourseDifficulty;
import com.ed.your_safety_24.exception.ResourceNotFoundException;
import com.ed.your_safety_24.mapper.CourseMapper;
import com.ed.your_safety_24.mapper.EmergencyMemoMapper;
import com.ed.your_safety_24.repository.CourseRepository;
import com.ed.your_safety_24.repository.UserRepository;
import com.ed.your_safety_24.security.SecurityUtils;
import com.ed.your_safety_24.service.course.CourseService;
import com.ed.your_safety_24.service.user.UserProgressService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CourseServiceImpl extends com.ed.your_safety_24.service.common.BaseService<Course, Long>
        implements CourseService {

    private final CourseRepository courseRepository;
    private final CourseMapper courseMapper;
    private final EmergencyMemoMapper emergencyMemoMapper;
    private final UserProgressService progressService;
    private final UserRepository userRepository;

    public CourseServiceImpl(CourseRepository repository, CourseMapper courseMapper,
            EmergencyMemoMapper emergencyMemoMapper,
            UserProgressService progressService,
            UserRepository userRepository) {
        super(repository);
        this.courseRepository = repository;
        this.courseMapper = courseMapper;
        this.emergencyMemoMapper = emergencyMemoMapper;
        this.progressService = progressService;
        this.userRepository = userRepository;
    }

    @Override
    protected String getEntityName() {
        return "Course";
    }

    @Override
    @Transactional
    public void updateCourse(Long id, CourseCreateDto dto) {
        if (id == null) {
            throw new IllegalArgumentException("ID курсу не може бути null");
        }
        Course course = findByIdOrThrow(id);
        // Оновити поля курсу з DTO
        course.setTitle(dto.getTitle());
        course.setDescription(dto.getDescription());
        course.setDifficulty(dto.getDifficulty());
        course.setPublished(dto.isPublished());
        // Update status if provided, otherwise keep existing status
        if (dto.getStatus() != null) {
            course.setStatus(dto.getStatus());
        }
        course.setThumbnailUrl(dto.getThumbnailUrl());
        // Додайте інші поля за потреби
        courseRepository.save(course);
    }

    @Override
    public void deleteCourse(Long id) {
        existsOrThrow(id, "Course with id " + id + " not found");
        courseRepository.deleteById(id);
    }

    @Override
    public void createCourse(CourseCreateDto dto) {
        Course course = courseMapper.toEntity(dto);
        // Якщо потрібно, додайте додаткову логіку ініціалізації полів або модулів
        courseRepository.save(course);
    }

    @Override
    @Transactional(readOnly = true)
    public List<CourseShortInfoDto> getAllPublishedCourses() {
        Page<Course> courses = courseRepository.findByIsPublishedIsTrue(Pageable.unpaged());
        return courseMapper.toShortInfoDtoList(courses.getContent());
    }

    @Override
    @Transactional(readOnly = true)
    public List<CourseResponse> getAllCourses() {
        return courseRepository.findAll().stream()
                .map(courseMapper::toResponse)
                .collect(Collectors.toList());
    }

    public CourseCreateDto getCourseCreateDto(Long id) {
        Course course = courseRepository.findByIdWithModulesAndContents(id)
                .orElseThrow(() -> new ResourceNotFoundException(getEntityName() + " with id " + id + " not found"));
        CourseCreateDto dto = new CourseCreateDto();
        dto.setId(course.getId());
        dto.setTitle(course.getTitle());
        dto.setDescription(course.getDescription());
        dto.setThumbnailUrl(course.getThumbnailUrl());
        dto.setDifficulty(course.getDifficulty());
        dto.setPublished(course.isPublished());
        // Заповніть інші поля, якщо потрібно
        return dto;
    }

    @Override
    @Transactional(readOnly = true)
    public CourseDetailsDto getCourseDetails(Long courseId) {
        Course course = courseRepository.findByIdWithModulesAndContents(courseId)
                .orElseThrow(() -> new ResourceNotFoundException("Course not found"));

        CourseDetailsDto dto = courseMapper.toDetailsDto(course);
        dto.setSafetyMemos(emergencyMemoMapper.toDtoList(course.getSafetyMemos()));

        // Add progress only for authenticated users
        if (SecurityUtils.isAuthenticated()) {
            Long userId = SecurityUtils.getCurrentUserId();
            if (userId != null) {
                UserProgressDto progress = progressService.getCourseProgressForUser(course.getId(), userId);
                dto.setUserProgress(progress);
                // Set enrollment status
                dto.setIsEnrolled(userRepository.existsByIdAndEnrolledCourses_Id(userId, courseId));
            }
        }

        return dto;
    }

    @Override
    @Transactional(readOnly = true)
    public Page<CourseShortInfoDto> getPublishedCoursesPage(Pageable pageable) {
        return courseRepository.findByIsPublishedIsTrue(pageable)
                .map(courseMapper::toShortInfoDto);
    }

    @Override
    @Transactional(readOnly = true)
    public List<CourseShortInfoDto> searchCourses(String query) {
        return courseMapper.toShortInfoDtoList(
                courseRepository.searchPublishedCourses(query));
    }

    @Override
    @Transactional(readOnly = true)
    public List<CourseShortInfoDto> filterCoursesByDifficulty(CourseDifficulty difficulty) {
        return courseMapper.toShortInfoDtoList(
                courseRepository.findByDifficultyAndIsPublishedIsTrue(difficulty));
    }

    @Override
    @Transactional(readOnly = true)
    public List<ModuleDto> getModulesByCourseId(Long courseId) {
        Course course = courseRepository.findByIdWithModulesAndContents(courseId)
                .orElseThrow(() -> new ResourceNotFoundException("Course not found"));
        return courseMapper.toModuleDtoList(course.getModules());
    }

    @Override
    public Long getTotalCourses() {
        return courseRepository.count();
    }

    @Override
    public Double getAverageCompletionRate() {
        return courseRepository.calculateAverageCompletionRate();
    }

    @Override
    @Transactional
    public void updateCourseStatus(Long courseId, com.ed.your_safety_24.enums.ContentStatus status) {
        Course course = findByIdOrThrow(courseId);
        course.setStatus(status);
        courseRepository.save(course);
    }

    @Override
    @Transactional(readOnly = true)
    public List<CourseShortInfoDto> getCoursesByStatus(com.ed.your_safety_24.enums.ContentStatus status) {
        return courseRepository.findByStatus(status).stream()
                .map(courseMapper::toShortInfoDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public void publishCourse(Long courseId) {
        Course course = findByIdOrThrow(courseId);
        course.setStatus(com.ed.your_safety_24.enums.ContentStatus.PUBLISHED);
        course.setPublished(true);
        courseRepository.save(course);
    }

    @Override
    @Transactional
    public void submitForReview(Long courseId) {
        updateCourseStatus(courseId, com.ed.your_safety_24.enums.ContentStatus.PENDING_REVIEW);
    }

    @Override
    @Transactional
    public void archiveCourse(Long courseId) {
        Course course = findByIdOrThrow(courseId);
        course.setStatus(com.ed.your_safety_24.enums.ContentStatus.ARCHIVED);
        course.setPublished(false);
        courseRepository.save(course);
    }
}
