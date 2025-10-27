package com.ed.your_safety_24.mapper;

import com.ed.your_safety_24.dto.module.ModuleDto;
import com.ed.your_safety_24.entity.Module;
import org.mapstruct.Context;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring", uses = ContentMapper.class)
public interface ModuleMapper {
    
    com.ed.your_safety_24.entity.Module toEntity(com.ed.your_safety_24.dto.course.ModuleCreateDto dto);

    @Mapping(target = "totalLessons", expression = "java(module.getContents() != null ? module.getContents().size() : 0)")
    @Mapping(target = "durationMinutes", expression = "java(calculateDuration(module))")
    @Mapping(target = "locked", expression = "java(checkIfLocked(module, userId))")
    ModuleDto toDto(Module module, @Context Long userId);

    @Mapping(target = "completedLessons", ignore = true)
    @Mapping(target = "progressPercentage", ignore = true)
    @Mapping(target = "locked", ignore = true)
    List<ModuleDto> toDtoList(List<Module> modules, @Context Long userId);

    default int calculateDuration(Module module) {
        return module.getContents().stream()
                .mapToInt(c -> c.getDurationMinutes() != null ? c.getDurationMinutes() : 0)
                .sum();
    }

    default boolean checkIfLocked(Module module, Long userId) {
        return module.getOrderInCourse() > 1 &&
                module.getCourse().getModules().stream()
                        .anyMatch(m -> m.getOrderInCourse() == module.getOrderInCourse() - 1 &&
                                !m.isCompletedForUser(userId));
    }
}
