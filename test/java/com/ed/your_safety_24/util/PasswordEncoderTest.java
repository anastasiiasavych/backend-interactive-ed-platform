package com.ed.your_safety_24.util;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Base64;

public class PasswordEncoderTest {

    public static void main(String[] args) {
        PasswordEncoder encoder = new BCryptPasswordEncoder();

        // Test password encoding
        String rawPassword = "testPassword123";
        String encodedPassword = encoder.encode(rawPassword);

        System.out.println("Raw password: " + rawPassword);
        System.out.println("Encoded password: " + encodedPassword);
        System.out.println("Matches: " + encoder.matches(rawPassword, encodedPassword));

        // Generate new JWT secret
        String secret = Base64.getEncoder().encodeToString(
                java.util.UUID.randomUUID().toString().getBytes());
        System.out.println("\nGenerated JWT Secret: " + secret);
    }
}
