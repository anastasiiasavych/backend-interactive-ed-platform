package com.ed.your_safety_24.controller.quiz;

import com.ed.your_safety_24.dto.ProgressDto;
import com.ed.your_safety_24.service.quiz.ProgressService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/progress")
@RequiredArgsConstructor
public class ProgressController {

    private final ProgressService progressService;

    @GetMapping
    public ResponseEntity<List<ProgressDto>> getUserProgress() {
        return ResponseEntity.ok(progressService.getUserProgress());
    }

    @GetMapping("/course/{courseId}")
    public ResponseEntity<ProgressDto> getCourseProgress(@PathVariable Long courseId) {
        return ResponseEntity.ok(progressService.getCourseProgress(courseId));
    }

    @PostMapping("/update")
    public ResponseEntity<Void> updateProgress(@RequestBody ProgressDto progress) {
        progressService.updateProgress(progress);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/completed-courses")
    public ResponseEntity<List<ProgressDto>> getCompletedCourses() {
        return ResponseEntity.ok(progressService.getCompletedCourses());
    }
}
