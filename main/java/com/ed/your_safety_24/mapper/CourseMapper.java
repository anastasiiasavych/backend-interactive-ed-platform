package com.ed.your_safety_24.mapper;

import com.ed.your_safety_24.dto.course.CourseDetailsDto;
import com.ed.your_safety_24.dto.course.CourseDto;
import com.ed.your_safety_24.dto.course.CourseRequest;
import com.ed.your_safety_24.dto.course.CourseCreateDto;
import com.ed.your_safety_24.dto.course.CourseResponse;
import com.ed.your_safety_24.dto.course.CourseShortInfoDto;
import com.ed.your_safety_24.dto.module.ModuleDto;
import com.ed.your_safety_24.entity.Course;
import com.ed.your_safety_24.entity.Module;
import org.mapstruct.*;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring", uses = {ModuleMapper.class, UserMapper.class, EmergencyMemoMapper.class})
public interface CourseMapper {

    @Named("toShortInfoDto")
    @Mapping(target = "id", source = "id")
    @Mapping(target = "title", source = "title")
    @Mapping(target = "shortDescription", source = "description")
    @Mapping(target = "thumbnailUrl", source = "thumbnailUrl")
    @Mapping(target = "difficulty", source = "difficulty")
    @Mapping(target = "durationHours", expression = "java(course.calculateDurationInHours())")
    @Mapping(target = "modulesCount", expression = "java(course.getModules() != null ? course.getModules().size() : 0)")
    @Mapping(target = "status", source = "status")
    @Mapping(target = "published", expression = "java(course.isPublished())")
    @Mapping(target = "category", source = "category")

    @Mapping(target = "averageRating", expression = "java(course.getAverageRating() != null ? course.getAverageRating() : 0.0)")
    @Mapping(target = "enrolled", constant = "false")
    @Mapping(target = "userProgress", expression = "java(0.0)")
    
    CourseShortInfoDto toShortInfoDto(Course course);
    
    @Mapping(target = "id", source = "id")
    @Mapping(target = "title", source = "title")
    @Mapping(target = "description", source = "description")
    @Mapping(target = "thumbnailUrl", source = "thumbnailUrl")
    @Mapping(target = "difficulty", source = "difficulty")
    @Mapping(target = "completed", constant = "false")
    @Mapping(target = "status", expression = "java(course.getStatus() != null ? course.getStatus() : com.ed.your_safety_24.enums.ContentStatus.DRAFT)")
    CourseDto toDto(Course course);


    @Mapping(target = "id", source = "id")
    @Mapping(target = "title", source = "title")
    @Mapping(target = "description", source = "description")
    @Mapping(target = "thumbnailUrl", source = "thumbnailUrl")
    @Mapping(target = "difficulty", source = "difficulty")

    @Mapping(target = "totalDurationHours", expression = "java(course.calculateDurationInHours())")
    @Mapping(target = "totalModules", expression = "java(course.getModules() != null ? course.getModules().size() : 0)")
    @Mapping(target = "totalLessons", expression = "java(course.getModules() != null ? course.getModules().stream().mapToInt(m -> m.getContents() != null ? m.getContents().size() : 0).sum() : 0)")
    @Mapping(target = "averageRating", expression = "java(course.getAverageRating() != null ? course.getAverageRating() : 0.0)")
    @Mapping(target = "isEnrolled", constant = "false")  
    @Mapping(target = "safetyMemos", source = "safetyMemos")
    @Mapping(target = "modules", expression = "java(mapModules(course.getModules(), null))")
    @Mapping(target = "userProgress", ignore = true)  
    CourseDetailsDto toDetailsDto(Course course);

    @Mapping(target = "title", source = "title")
    @Mapping(target = "description", source = "description")
    @Mapping(target = "difficulty", source = "difficulty")
    @Mapping(target = "thumbnailUrl", source = "imageUrl")
    @Mapping(target = "status", expression = "java(com.ed.your_safety_24.enums.ContentStatus.DRAFT)")
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "enrolledUsers", ignore = true)
    @Mapping(target = "safetyMemos", ignore = true)
    @Mapping(target = "progress", ignore = true)
    @Mapping(target = "averageRating", ignore = true)
    @Mapping(target = "category", ignore = true)

    @Mapping(target = "published", constant = "false")
    @Mapping(target = "modules", ignore = true)
    Course toEntity(CourseRequest request);

    @Mapping(target = "id", ignore = true)  
    @Mapping(target = "title", source = "title")
    @Mapping(target = "description", source = "description")
    @Mapping(target = "thumbnailUrl", source = "thumbnailUrl")

    @Mapping(target = "difficulty", source = "difficulty")
    @Mapping(target = "category", source = "category")
    @Mapping(target = "published", source = "published")
    @Mapping(target = "status", expression = "java(request.getStatus() != null ? request.getStatus() : com.ed.your_safety_24.enums.ContentStatus.DRAFT)")
    @Mapping(target = "averageRating", ignore = true)  
    @Mapping(target = "enrolledUsers", ignore = true)  
    @Mapping(target = "safetyMemos", ignore = true)  
    @Mapping(target = "progress", ignore = true)  
    @Mapping(target = "modules", ignore = true)  
    Course toEntity(CourseCreateDto request);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "title", source = "title")
    @Mapping(target = "description", source = "description")
    @Mapping(target = "difficulty", source = "difficulty")
    @Mapping(target = "thumbnailUrl", source = "imageUrl")
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "modules", ignore = true)
    @Mapping(target = "enrolledUsers", ignore = true)
    @Mapping(target = "safetyMemos", ignore = true)
    @Mapping(target = "progress", ignore = true)
    @Mapping(target = "averageRating", ignore = true)
    @Mapping(target = "category", ignore = true)

    @Mapping(target = "published", ignore = true)
    @Mapping(target = "status", ignore = true)
    void updateCourseFromRequest(CourseRequest request, @MappingTarget Course course);

    @Mapping(target = "id", source = "id")
    @Mapping(target = "title", source = "title")
    @Mapping(target = "description", source = "description")
    @Mapping(target = "modules", source = "modules")
    @Mapping(target = "category", source = "category")
    @Mapping(target = "difficulty", expression = "java(course.getDifficulty() != null ? course.getDifficulty().name() : null)")
    @Mapping(target = "durationMinutes", expression = "java(course.calculateDurationInHours() * 60)")
    @Mapping(target = "published", source = "published")
    CourseResponse toResponse(Course course);

    default List<CourseResponse> toCourseResponseList(List<Course> courses) {
        if (courses == null) {
            return java.util.Collections.emptyList();
        }
        return courses.stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    @IterableMapping(qualifiedByName = "toShortInfoDto")
    List<CourseShortInfoDto> toShortInfoDtoList(List<Course> courses);

    default int calculateDuration(Course course) {
        if (course.getModules() == null) return 0;
        return course.getModules().stream()
                .mapToInt(module -> Optional.ofNullable(module.getDurationMinutes()).orElse(0))
                .sum() / 60;
    }

    @Named("mapModules")
    default List<ModuleDto> mapModules(List<Module> modules, @Context Long userId) {
        if (modules == null) return null;
        return modules.stream()
                .map(module -> ((ModuleMapper) this).toDto(module, userId))
                .collect(Collectors.toList());
    }

    default List<ModuleDto> toModuleDtoList(List<Module> modules) {
        if (modules == null) return null;
        return modules.stream()
                .map(module -> ((ModuleMapper) this).toDto(module, null))
                .collect(Collectors.toList());
    }
    
    
}
