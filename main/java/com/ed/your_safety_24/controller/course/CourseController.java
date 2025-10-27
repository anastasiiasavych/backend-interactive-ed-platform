package com.ed.your_safety_24.controller.course;

import com.ed.your_safety_24.dto.course.CourseDetailsDto;
import com.ed.your_safety_24.dto.course.CourseCreateDto;
import com.ed.your_safety_24.dto.course.CourseShortInfoDto;
import com.ed.your_safety_24.dto.module.ModuleDto;
import org.springframework.security.access.prepost.PreAuthorize;
import com.ed.your_safety_24.mapper.CourseMapper;
import com.ed.your_safety_24.service.course.CourseService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/api/courses")
@RequiredArgsConstructor
public class CourseController {

    private final CourseService courseService;
    private final CourseMapper courseMapper;

    @GetMapping
    public ResponseEntity<List<CourseShortInfoDto>> getAllCourses() {
        return ResponseEntity.ok(courseService.getAllPublishedCourses());
    }

    @GetMapping("/{id}")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<CourseDetailsDto> getCourseDetails(@PathVariable Long id) {
        return ResponseEntity.ok(courseService.getCourseDetails(id));
    }

    @GetMapping("/{courseId}/modules")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<List<ModuleDto>> getModulesByCourse(@PathVariable Long courseId) {
        return ResponseEntity.ok(courseService.getModulesByCourseId(courseId));
    }

    @com.ed.your_safety_24.security.AdminRequired
    @PostMapping
    public ResponseEntity<CourseDetailsDto> createCourse(@RequestBody CourseCreateDto courseDto) {
        courseService.createCourse(courseDto);
        return ResponseEntity.ok().build();
    }

    @com.ed.your_safety_24.security.AdminRequired
    @PutMapping("/{courseId}/status")
    public ResponseEntity<Void> updateCourseStatus(
            @PathVariable Long courseId,
            @RequestParam com.ed.your_safety_24.enums.ContentStatus status) {
        courseService.updateCourseStatus(courseId, status);
        return ResponseEntity.ok().build();
    }

    @com.ed.your_safety_24.security.AdminRequired
    @PostMapping("/{courseId}/publish")
    public ResponseEntity<Void> publishCourse(@PathVariable Long courseId) {
        courseService.publishCourse(courseId);
        return ResponseEntity.ok().build();
    }

    @com.ed.your_safety_24.security.AdminRequired
    @PostMapping("/{courseId}/submit-review")
    public ResponseEntity<Void> submitForReview(@PathVariable Long courseId) {
        courseService.submitForReview(courseId);
        return ResponseEntity.ok().build();
    }

    @com.ed.your_safety_24.security.AdminRequired
    @PostMapping("/{courseId}/archive")
    public ResponseEntity<Void> archiveCourse(@PathVariable Long courseId) {
        courseService.archiveCourse(courseId);
        return ResponseEntity.ok().build();
    }

    @com.ed.your_safety_24.security.AdminRequired
    @GetMapping("/status/{status}")
    public ResponseEntity<List<CourseShortInfoDto>> getCoursesByStatus(
            @PathVariable com.ed.your_safety_24.enums.ContentStatus status) {
        return ResponseEntity.ok(courseService.getCoursesByStatus(status));
    }
}
