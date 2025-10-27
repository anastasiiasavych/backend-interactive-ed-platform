package com.ed.your_safety_24.mapper;

import com.ed.your_safety_24.dto.UserProgressDto;
import com.ed.your_safety_24.entity.UserProgress;
import org.mapstruct.*;

@Mapper(componentModel = "spring", uses = {CourseMapper.class})
public interface UserProgressMapper {

    @Mapping(target = "course", source = "progress.course", qualifiedByName = "toShortInfoDto")
    @Mapping(target = "progressPercentage", expression = "java(calculateProgressPercentage(progress))")
    @Mapping(target = "completed", expression = "java(isCourseCompleted(progress))")
    @Mapping(target = "startDate", source = "startDate")
    @Mapping(target = "completionDate", source = "completedDate")
    @Mapping(target = "lastAccessed", source = "lastAccessedDate")
    @Mapping(target = "completedModules", source = "completedModules")
    @Mapping(target = "totalModules", expression = "java(getTotalModules(progress))")
    @Mapping(target = "completedLessons", source = "completedLessons")
    @Mapping(target = "totalLessons", expression = "java(calculateTotalLessons(progress))")
    @Mapping(target = "modulesProgress", ignore = true) 
    UserProgressDto toDto(UserProgress progress);

    @AfterMapping
    default void calculateAdditionalFields(UserProgress progress, @MappingTarget UserProgressDto dto) {
        if (dto.getCompletedModules() != null && dto.getTotalModules() != null && dto.getTotalModules() > 0) {
            dto.setModulesProgress((int) ((dto.getCompletedModules() * 100.0) / dto.getTotalModules()));
        }
    }

    default int calculateProgressPercentage(UserProgress progress) {
        int totalLessons = calculateTotalLessons(progress);
        if (totalLessons == 0) {
            return 0;
        }
        return (int) ((progress.getCompletedLessons() * 100.0) / totalLessons);
    }

    default int calculateTotalLessons(UserProgress progress) {
        if (progress.getCourse() == null || progress.getCourse().getModules() == null) {
            return 0;
        }
        return progress.getCourse().getModules().stream()
                .mapToInt(module -> module.getContents() != null ? module.getContents().size() : 0)
                .sum();
    }

    default int getTotalModules(UserProgress progress) {
        return progress.getCourse() != null ? progress.getCourse().getModules().size() : 0;
    }

    default boolean isCourseCompleted(UserProgress progress) {
        return progress.getCompletedDate() != null;
    }
}
