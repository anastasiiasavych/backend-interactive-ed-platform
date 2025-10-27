package com.ed.your_safety_24.controller.auth;

import com.ed.your_safety_24.service.course.CourseService;
import com.ed.your_safety_24.service.course.ModuleService;
import com.ed.your_safety_24.service.user.UserService;
import lombok.RequiredArgsConstructor;
import com.ed.your_safety_24.security.AdminRequired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import com.ed.your_safety_24.dto.course.CourseCreateDto;

@Controller
@RequestMapping("/admin")
@AdminRequired
@RequiredArgsConstructor
public class AdminController {

    private final UserService userService;
    private final CourseService courseService;
    private final ModuleService moduleService;

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        // Add statistics to the model
        model.addAttribute("totalUsers", userService.getTotalUsers());
        model.addAttribute("totalCourses", courseService.getTotalCourses());
        model.addAttribute("totalModules", moduleService.getTotalModules());
        model.addAttribute("completionRate", courseService.getAverageCompletionRate());
        return "admin/dashboard";
    }

    // GET: Перелік курсів для адміністратора
    @GetMapping("/courses")
    public String showCourseList(Model model, org.springframework.security.web.csrf.CsrfToken csrfToken) {
        model.addAttribute("courses", courseService.getAllCourses());
        model.addAttribute("_csrf", csrfToken);
        return "admin-course-list";
    }

    // GET: Форма створення курсу
    @GetMapping("/courses/create")
    public String showCourseCreateForm(Model model) {
        CourseCreateDto course = new CourseCreateDto();
        // Ensure modules is not null
        if (course.getModules() == null) {
            course.setModules(new java.util.ArrayList<>());
        }
        // For each module, ensure contentItems is not null
        for (var module : course.getModules()) {
            if (module.getContentItems() == null) {
                module.setContentItems(new java.util.ArrayList<>());
            }
        }
        model.addAttribute("course", course);
        // Provide a newLesson for modal usage (per module, handled in Thymeleaf loop)
        model.addAttribute("newLesson", new com.ed.your_safety_24.dto.course.LessonCreateDto());
        return "admin-course-create";
    }

    // POST: Обробка створення курсу
    @PostMapping("/courses/create")
    public String createCourse(@ModelAttribute("course") CourseCreateDto courseCreateDto) {
        courseService.createCourse(courseCreateDto);
        return "redirect:/admin/dashboard";
    }

    // GET: Форма редагування курсу
    @GetMapping("/courses/edit/{id}")
    public String showEditCourseForm(@PathVariable Long id, Model model) {
        model.addAttribute("course", courseService.getCourseCreateDto(id));
        return "admin-course-edit";
    }

    // POST: Збереження змін курсу
    @PostMapping("/courses/edit/{id}")
    public String editCourse(@PathVariable Long id,
            @ModelAttribute("course") com.ed.your_safety_24.dto.course.CourseCreateDto courseDto) {
        courseService.updateCourse(id, courseDto);
        return "redirect:/admin/courses";
    }

    // POST: Видалення курсу
    @PostMapping("/courses/delete/{id}")
    public String deleteCourse(@PathVariable Long id) {
        courseService.deleteCourse(id);
        return "redirect:/admin/courses";
    }

    // GET: Render module form fragment for dynamic module addition
    @GetMapping("/fragments/module-form")
    public String getModuleFormFragment(@RequestParam("moduleIndex") int moduleIndex, Model model) {
        var module = new com.ed.your_safety_24.dto.course.ModuleCreateDto();
        module.setContentItems(new java.util.ArrayList<>());
        model.addAttribute("module", module);
        model.addAttribute("moduleIndex", moduleIndex);
        // For the modal
        model.addAttribute("newLesson", new com.ed.your_safety_24.dto.course.LessonCreateDto());
        return "fragments/module-form :: moduleForm";
    }
}
