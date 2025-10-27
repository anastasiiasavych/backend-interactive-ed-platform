package com.ed.your_safety_24.controller.auth;

import com.ed.your_safety_24.dto.AuthResponseDto;
import com.ed.your_safety_24.dto.user.UserLoginDto;
import com.ed.your_safety_24.dto.user.UserRegistrationDto;
import com.ed.your_safety_24.dto.UserResponseDto;
import com.ed.your_safety_24.security.JwtTokenProvider;
import com.ed.your_safety_24.service.auth.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.AuthenticationException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpServletRequest;

@Controller
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;
    private final AuthenticationManager authenticationManager;
    private final JwtTokenProvider jwtTokenProvider;

    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    @GetMapping("/registration")
    public String registrationPage() {
        return "registration";
    }

    @PostMapping("/api/auth/login")
    @ResponseBody
    public ResponseEntity<AuthResponseDto> loginRest(@RequestBody UserLoginDto loginDto) {
        try {
            var authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            loginDto.getEmail(),
                            loginDto.getPassword()));

            String token = jwtTokenProvider.generateToken(authentication.getName());
            UserResponseDto userDto = authService.getUserProfile(authentication.getName());

            return ResponseEntity.ok(new AuthResponseDto(token, userDto));
        } catch (AuthenticationException e) {
            return ResponseEntity.status(401).build();
        }
    }

    @PostMapping("/api/auth/register")
    @ResponseBody
    public ResponseEntity<AuthResponseDto> registerRest(@RequestBody UserRegistrationDto registrationDto) {
        try {
            var user = authService.register(registrationDto);
            String token = jwtTokenProvider.generateToken(user.getEmail());

            return ResponseEntity.ok(new AuthResponseDto(token, new UserResponseDto(user)));
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
}
