package com.ed.your_safety_24.service.impl;

import com.ed.your_safety_24.repository.ModuleRepository;
import com.ed.your_safety_24.service.course.ModuleService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ModuleServiceImpl implements ModuleService {
    private final ModuleRepository moduleRepository;
    private final com.ed.your_safety_24.repository.CourseRepository courseRepository;
    private final com.ed.your_safety_24.mapper.ModuleMapper moduleMapper;

    @Override
    public Long getTotalModules() {
        return moduleRepository.count();
    }

    @Override
    public void createModuleForCourse(Long courseId, com.ed.your_safety_24.dto.course.ModuleCreateDto dto) {
        var course = courseRepository.findById(courseId)
                .orElseThrow(() -> new com.ed.your_safety_24.exception.ResourceNotFoundException("Course not found"));
        var module = moduleMapper.toEntity(dto);
        module.setCourse(course);
        moduleRepository.save(module);
    }

    @Override
    public Optional<com.ed.your_safety_24.entity.Module> findById(Long id) {
        return moduleRepository.findById(id);
    }
}
