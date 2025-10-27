package com.ed.your_safety_24.service.course;

import com.ed.your_safety_24.entity.Module;
import java.util.Optional;

public interface ModuleService {
    Long getTotalModules();

    void createModuleForCourse(Long courseId, com.ed.your_safety_24.dto.course.ModuleCreateDto dto);

    Optional<Module> findById(Long id);
}

