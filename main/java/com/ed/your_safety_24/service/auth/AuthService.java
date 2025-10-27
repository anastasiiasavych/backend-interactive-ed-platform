package com.ed.your_safety_24.service.auth;

import com.ed.your_safety_24.dto.user.UserRegistrationDto;
import com.ed.your_safety_24.dto.*;
import com.ed.your_safety_24.dto.user.UserLoginDto;
import com.ed.your_safety_24.entity.User;
import com.ed.your_safety_24.exception.AlreadyExistsException;
import com.ed.your_safety_24.exception.*;
import com.ed.your_safety_24.mapper.UserMapper;
import com.ed.your_safety_24.repository.UserRepository;
import com.ed.your_safety_24.security.JwtTokenProvider;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenProvider tokenProvider;
    private final AuthenticationManager authenticationManager;
    private final UserMapper userMapper;

    public UserResponseDto register(UserRegistrationDto dto) {
        // Перевірка наявності користувача
        if (userRepository.existsByEmail(dto.getEmail())) {
            log.warn("Спроба реєстрації з існуючим email: {}", dto.getEmail());
            throw new AlreadyExistsException("Користувач з email " + dto.getEmail() + " вже існує");
        }

        // Маппінг DTO до сутності
        User user = userMapper.toEntity(dto, passwordEncoder);
        User savedUser = userRepository.save(user);
        log.info("Зареєстровано нового користувача: {}", savedUser.getEmail());

        return userMapper.toResponseDto(savedUser);
    }

    public AuthResponseDto authenticate(UserLoginDto dto) {
        // Аутентифікація через Spring Security
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(dto.getEmail(), dto.getPassword()));

        // Отримання користувача з БД
        User user = userRepository.findByEmail(dto.getEmail())
                .orElseThrow(() -> {
                    log.error("Користувача не знайдено після успішної аутентифікації: {}", dto.getEmail());
                    return new NotFoundException("Користувача не знайдено");
                });

        // Оновити останній вхід
        user.setLastLogin(java.time.LocalDateTime.now());
        userRepository.save(user);
        // Генерація JWT токена
        String token = tokenProvider.generateToken(user.getEmail());
        log.info("Згенеровано токен для користувача: {}", user.getEmail());

        UserResponseDto userDto = userMapper.toResponseDto(user);
        return new AuthResponseDto(token, userDto);
    }

    public UserResponseDto getUserProfile(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new NotFoundException("User not found with email: " + email));
        return userMapper.toResponseDto(user);
    }
}
