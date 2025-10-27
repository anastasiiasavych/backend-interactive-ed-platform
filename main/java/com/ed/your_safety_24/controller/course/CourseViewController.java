package com.ed.your_safety_24.controller.course;

import com.ed.your_safety_24.dto.course.CourseDetailsDto;
import com.ed.your_safety_24.service.course.CourseService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/courses")
@RequiredArgsConstructor
public class CourseViewController {
    private final CourseService courseService;

    @GetMapping("/{id}")
    public String showCourseDetails(@PathVariable("id") Long id, Model model) {
        CourseDetailsDto course = courseService.getCourseDetails(id);
        model.addAttribute("course", course);
        return "course-details";
    }
}
