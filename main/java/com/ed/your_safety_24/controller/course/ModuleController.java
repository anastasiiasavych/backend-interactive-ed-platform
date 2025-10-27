package com.ed.your_safety_24.controller.course;

import com.ed.your_safety_24.dto.course.ModuleCreateDto;
import com.ed.your_safety_24.service.course.ModuleService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/courses/{courseId}/modules")
public class ModuleController {
    private final ModuleService moduleService;

    public ModuleController(ModuleService moduleService) {
        this.moduleService = moduleService;
    }

    @GetMapping("/new")
    public String showCreateModuleForm(@PathVariable Long courseId, Model model) {
        ModuleCreateDto module = new ModuleCreateDto();
        model.addAttribute("module", module);
        model.addAttribute("courseId", courseId);
        return "module-create";
    }

    @PostMapping
    public String createModule(@PathVariable Long courseId, @ModelAttribute ModuleCreateDto moduleDto) {
        moduleService.createModuleForCourse(courseId, moduleDto);
        return "redirect:/courses/" + courseId;
    }
}
