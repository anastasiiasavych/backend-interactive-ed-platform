package com.ed.your_safety_24.controller.course;

import com.ed.your_safety_24.dto.course.LessonCreateDto;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

@Controller
@RequestMapping("/admin/lessons")
public class LessonController {

    private final com.ed.your_safety_24.service.course.LessonService lessonService;

    public LessonController(com.ed.your_safety_24.service.course.LessonService lessonService) {
        this.lessonService = lessonService;
    }

    @GetMapping("/create")
    public String showLessonCreateForm(Model model) {
        model.addAttribute("lesson", new LessonCreateDto());
        return "lesson-create";
    }

    @PostMapping("/create")
    public String createLesson(@ModelAttribute("lesson") LessonCreateDto lessonCreateDto) {
        lessonService.createLesson(lessonCreateDto);
        return "redirect:/admin/dashboard";
    }
}
