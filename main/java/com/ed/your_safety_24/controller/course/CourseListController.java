package com.ed.your_safety_24.controller.course;

import com.ed.your_safety_24.dto.course.CourseShortInfoDto;
import com.ed.your_safety_24.service.course.CourseService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;
import jakarta.servlet.http.HttpServletRequest;

@Controller
@RequestMapping("/courses")
public class CourseListController {

    private final CourseService courseService;

    public CourseListController(CourseService courseService) {
        this.courseService = courseService;
    }

    @GetMapping
    public String showCourseList(Model model, HttpServletRequest request) {
        List<?> courses = courseService.getAllCourses();
        model.addAttribute("courses", courses);

        String userEmail = (String) request.getSession().getAttribute("CURRENT_USER");
        model.addAttribute("userEmail", userEmail);

        String jwtToken = (String) request.getSession().getAttribute("JWT_TOKEN");
        model.addAttribute("jwtToken", jwtToken);

        return "course-list";
    }
}
