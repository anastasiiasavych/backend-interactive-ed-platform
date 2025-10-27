package com.ed.your_safety_24.service;

import com.ed.your_safety_24.entity.Course;
import com.ed.your_safety_24.repository.CourseRepository;
import com.ed.your_safety_24.service.course.CourseService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CourseServiceTest {

    @Mock
    private CourseRepository courseRepository;

    @InjectMocks
    private CourseService courseService;

    @Test
    void getAllCourses_ShouldReturnList() {
        List<Course> mockCourses = Arrays.asList(new Course(), new Course());
        when(courseRepository.findAll()).thenReturn(mockCourses);

        List<?> result = courseService.getAllCourses();
        assertNotNull(result);
        verify(courseRepository, times(1)).findAll();
    }

    @Test
    void getCourseById_ShouldReturnCourse() {
        Long courseId = 1L;
        Course course = new Course();
        course.setId(courseId);
        when(courseRepository.findById(courseId)).thenReturn(Optional.of(course));

        assertDoesNotThrow(() -> courseService.getCourseById(courseId));
        verify(courseRepository, times(1)).findById(courseId);
    }
}

