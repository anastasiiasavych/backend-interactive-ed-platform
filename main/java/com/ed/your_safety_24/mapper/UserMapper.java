package com.ed.your_safety_24.mapper;

import com.ed.your_safety_24.dto.AuthResponseDto;
import com.ed.your_safety_24.dto.UserDto;
import com.ed.your_safety_24.dto.UserProgressDto;
import com.ed.your_safety_24.dto.UserResponseDto;
import com.ed.your_safety_24.dto.course.CourseShortInfoDto;
import com.ed.your_safety_24.dto.user.UserRegistrationDto;
import com.ed.your_safety_24.dto.user.UserProfileDto;
import com.ed.your_safety_24.entity.Course;
import com.ed.your_safety_24.entity.User;
import com.ed.your_safety_24.entity.UserProgress;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.List;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring", imports = { java.util.stream.Collectors.class })
public interface UserMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "password", expression = "java(encodePassword(dto.getPassword(), passwordEncoder))")
    @Mapping(target = "progress", ignore = true)
    @Mapping(target = "role", constant = "USER")
    User toEntity(UserRegistrationDto dto, PasswordEncoder passwordEncoder);

    @Mapping(target = "password", ignore = true)
    UserRegistrationDto toUserRegistrationDto(User user);

    @Mapping(target = "id", source = "id")
    @Mapping(target = "email", source = "email")
    @Mapping(target = "firstName", source = "firstName")
    @Mapping(target = "lastName", source = "lastName")
    UserDto toDto(User user);

    @Mapping(target = "id", source = "id")
    @Mapping(target = "email", source = "email")
    @Mapping(target = "firstName", source = "firstName")
    @Mapping(target = "lastName", source = "lastName")
    @Mapping(target = "role", source = "role")
    @Mapping(target = "progress", expression = "java(mapProgressList(user.getProgress()))")
    UserResponseDto toResponseDto(User user);

    @Mapping(target = "token", source = "token")
    @Mapping(target = "user", source = "user")
    AuthResponseDto toAuthResponse(String token, UserResponseDto user);

    @Mapping(target = "id", source = "id")
    @Mapping(target = "email", source = "email")
    @Mapping(target = "firstName", source = "firstName")
    @Mapping(target = "lastName", source = "lastName")
    @Mapping(target = "role", source = "role")
    @Mapping(target = "completedCourses", expression = "java(countCompletedCourses(user))")
    @Mapping(target = "coursesInProgress", expression = "java(countCoursesInProgress(user))")
    @Mapping(target = "lastLogin", source = "lastLogin")
    UserProfileDto toUserProfileDto(User user);

    @Mapping(target = "id", source = "id")
    @Mapping(target = "course", expression = "java(toCourseShortInfoDto(userProgress.getCourse()))")
    @Mapping(target = "progressPercentage", expression = "java(calculateProgressPercentage(userProgress))")
    @Mapping(target = "completed", expression = "java(userProgress.getCompletedDate() != null)")
    @Mapping(target = "startDate", source = "startDate")
    @Mapping(target = "completionDate", source = "completedDate")
    @Mapping(target = "lastAccessed", source = "lastAccessedDate")
    @Mapping(target = "completedModules", source = "completedModules")
    @Mapping(target = "totalModules", expression = "java(userProgress.getCourse().getModules().size())")
    @Mapping(target = "modulesProgress", expression = "java(calculateModulesProgress(userProgress))")
    UserProgressDto toUserProgressDto(UserProgress userProgress);

    default List<UserProgressDto> mapProgressList(List<UserProgress> progressList) {
        if (progressList == null) {
            return java.util.Collections.emptyList();
        }
        return progressList.stream()
                .map(this::toUserProgressDto)
                .collect(Collectors.toList());
    }

    default Integer calculateProgressPercentage(UserProgress userProgress) {
        if (userProgress.getTotalQuestions() == 0) {
            return 0;
        }
        return (int) ((userProgress.getCorrectAnswers() / (double) userProgress.getTotalQuestions()) * 100);
    }

    default Integer calculateModulesProgress(UserProgress userProgress) {
        if (userProgress.getCourse().getModules().isEmpty()) {
            return 0;
        }
        return (int) ((userProgress.getCompletedModules() / (double) userProgress.getCourse().getModules().size())
                * 100);
    }

    default CourseShortInfoDto toCourseShortInfoDto(Course course) {
        if (course == null) {
            return null;
        }
        CourseShortInfoDto dto = new CourseShortInfoDto();
        dto.setId(course.getId());
        dto.setTitle(course.getTitle());
        dto.setShortDescription(course.getDescription());
        dto.setThumbnailUrl(course.getThumbnailUrl());
        return dto;
    }

    default Integer countCompletedCourses(User user) {
        return (int) user.getProgress().stream()
                .filter(userProgress -> userProgress.getCompletedDate() != null)
                .count();
    }

    default Integer countCoursesInProgress(User user) {
        return (int) user.getProgress().stream()
                .filter(userProgress -> userProgress.getCompletedDate() == null)
                .count();
    }

    default String encodePassword(String rawPassword, PasswordEncoder passwordEncoder) {
        return rawPassword != null ? passwordEncoder.encode(rawPassword) : null;
    }
}