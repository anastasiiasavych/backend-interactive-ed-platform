package com.ed.your_safety_24.service.course;

import com.ed.your_safety_24.dto.course.CourseDetailsDto;
import com.ed.your_safety_24.dto.course.CourseResponse;
import com.ed.your_safety_24.dto.course.CourseShortInfoDto;
import com.ed.your_safety_24.dto.module.ModuleDto;
import com.ed.your_safety_24.enums.CourseDifficulty;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface CourseService {
    void updateCourse(Long id, com.ed.your_safety_24.dto.course.CourseCreateDto dto);

    void deleteCourse(Long id);

    void createCourse(com.ed.your_safety_24.dto.course.CourseCreateDto dto);

    List<CourseShortInfoDto> getAllPublishedCourses();

    List<CourseResponse> getAllCourses();

    CourseDetailsDto getCourseDetails(Long courseId);

    Page<CourseShortInfoDto> getPublishedCoursesPage(Pageable pageable);

    List<CourseShortInfoDto> searchCourses(String query);

    List<CourseShortInfoDto> filterCoursesByDifficulty(CourseDifficulty difficulty);

    List<ModuleDto> getModulesByCourseId(Long courseId);

    Long getTotalCourses();

    Double getAverageCompletionRate();

    com.ed.your_safety_24.dto.course.CourseCreateDto getCourseCreateDto(Long id);

    void updateCourseStatus(Long courseId, com.ed.your_safety_24.enums.ContentStatus status);

    List<CourseShortInfoDto> getCoursesByStatus(com.ed.your_safety_24.enums.ContentStatus status);

    void publishCourse(Long courseId);

    void submitForReview(Long courseId);

    void archiveCourse(Long courseId);
}

