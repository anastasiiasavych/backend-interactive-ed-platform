package com.ed.your_safety_24;

import org.junit.jupiter.api.Test;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class PasswordTest {

    @Test
    public void testPasswordHash() {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        String rawPassword = "password123";
        String existingHash = "$2a$10$zQrNHRBfLLHBCBvgVYDNxOJBZFIJGKRJmZXiVMFEVbfGVCqPXIhbO";
        
        System.out.println("Raw password: " + rawPassword);
        System.out.println("Existing hash: " + existingHash);
        System.out.println("New hash: " + encoder.encode(rawPassword));
        System.out.println("Matches: " + encoder.matches(rawPassword, existingHash));
    }
}
