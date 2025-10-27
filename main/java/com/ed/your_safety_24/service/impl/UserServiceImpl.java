package com.ed.your_safety_24.service.impl;

import com.ed.your_safety_24.dto.UserResponseDto;
import com.ed.your_safety_24.dto.user.UserProfileDto;
import com.ed.your_safety_24.dto.user.UserRegistrationDto;
import com.ed.your_safety_24.dto.user.UserUpdateDto;
import com.ed.your_safety_24.dto.CourseResponseDto;
import com.ed.your_safety_24.entity.User;
import com.ed.your_safety_24.exception.ResourceNotFoundException;
import com.ed.your_safety_24.mapper.UserMapper;
import com.ed.your_safety_24.repository.UserRepository;
import com.ed.your_safety_24.service.user.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl extends com.ed.your_safety_24.service.common.BaseService<User, Long>
        implements UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final UserMapper userMapper;

    public UserServiceImpl(UserRepository repository, PasswordEncoder passwordEncoder, UserMapper userMapper) {
        super(repository);
        this.userRepository = repository;
        this.passwordEncoder = passwordEncoder;
        this.userMapper = userMapper;
    }

    @Override
    protected String getEntityName() {
        return "User";
    }

    @Value("${app.upload.dir:${user.home}/uploads}")
    private String uploadDir;

    @Override
    @Transactional
    public UserResponseDto registerUser(UserRegistrationDto registrationDto) {
        if (userRepository.existsByEmail(registrationDto.getEmail())) {
            throw new ResourceNotFoundException("Email already exists");
        }
        User user = userMapper.toEntity(registrationDto, passwordEncoder);
        user = userRepository.save(user);
        return userMapper.toResponseDto(user);
    }

    @Override
    public UserProfileDto getUserProfile(Long userId) {
        User user = findByIdOrThrow(userId);
        return userMapper.toUserProfileDto(user);
    }

    @Override
    public UserProfileDto getCurrentUserProfile() {
        User user = getCurrentUser();
        return userMapper.toUserProfileDto(user);
    }

    @Override
    public UserResponseDto getCurrentUserProgress() {
        User user = getCurrentUser();
        return userMapper.toResponseDto(user);
    }

    @Override
    @Transactional
    public UserProfileDto updateCurrentUser(UserUpdateDto dto) {
        User user = getCurrentUser();

        if (dto.getFirstName() != null) {
            user.setFirstName(dto.getFirstName());
        }

        if (dto.getLastName() != null) {
            user.setLastName(dto.getLastName());
        }

        if (dto.getEmail() != null) {
            user.setEmail(dto.getEmail());
        }

        if (dto.getPhoneNumber() != null) {
            user.setPhoneNumber(dto.getPhoneNumber());
        }

        if (dto.getAvatarUrl() != null) {
            user.setAvatarUrl(dto.getAvatarUrl());
        }

        if (dto.getNewPassword() != null && !dto.getNewPassword().isEmpty()) {
            validatePasswordChange(dto, user);
            user.setPassword(passwordEncoder.encode(dto.getNewPassword()));
        }

        return userMapper.toUserProfileDto(userRepository.save(user));
    }

    @Override
    public User getUserById(Long userId) {
        return findByIdOrThrow(userId);
    }

    @Override
    public List<CourseResponseDto> getCurrentUserCourses() {
        User user = getCurrentUser();
        return user.getEnrolledCourses().stream()
                .map(course -> {
                    CourseResponseDto response = new CourseResponseDto();
                    response.setId(course.getId());
                    response.setTitle(course.getTitle());
                    response.setDescription(course.getDescription());
                    response.setThumbnailUrl(course.getThumbnailUrl());
                    response.setDifficulty(course.getDifficulty());
                    response.setPublished(course.isPublished());
                    response.setNumberOfModules(course.getModules().size());
                    response.setCompleted(user.getProgresses().stream()
                            .filter(p -> p.getCourse().equals(course))
                            .findFirst()
                            .map(p -> p.isCompleted())
                            .orElse(false));
                    return response;
                })
                .collect(Collectors.toList());
    }

    @Override
    public String uploadAvatar(MultipartFile file) throws IOException {
        Path uploadPath = Paths.get(uploadDir);
        if (!Files.exists(uploadPath)) {
            Files.createDirectories(uploadPath);
        }

        String originalFilename = file.getOriginalFilename();
        if (originalFilename == null || originalFilename.isEmpty()) {
            throw new IllegalArgumentException("Некоректний файл");
        }

        String fileExtension = originalFilename.substring(originalFilename.lastIndexOf('.'));
        String fileName = UUID.randomUUID().toString() + fileExtension;

        Path filePath = uploadPath.resolve(fileName);
        Files.copy(file.getInputStream(), filePath);

        return "/uploads/" + fileName;
    }

    @Override
    public Long getTotalUsers() {
        return userRepository.count();
    }

    private void validatePasswordChange(UserUpdateDto dto, User user) {
        if (dto.getCurrentPassword() == null || dto.getCurrentPassword().isEmpty()) {
            throw new IllegalArgumentException("Current password is required");
        }

        if (!passwordEncoder.matches(dto.getCurrentPassword(), user.getPassword())) {
            throw new IllegalArgumentException("Current password is incorrect");
        }
    }

    private User getCurrentUser() {
        String email = getCurrentUserEmail();
        return userRepository.findByEmail(email)
                .orElseThrow(
                        () -> new ResourceNotFoundException(getEntityName() + " with email " + email + " not found"));
    }
}
