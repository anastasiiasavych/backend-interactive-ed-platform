package com.ed.your_safety_24.service.auth;

import com.ed.your_safety_24.entity.User;
import com.ed.your_safety_24.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collections;

@Service
@RequiredArgsConstructor
@Slf4j
public class CustomUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        log.debug("Looking up user with email: {}", email);

        // Find user by email
        java.util.Optional<User> userOpt = userRepository.findByEmail(email);

        if (!userOpt.isPresent()) {
            log.warn("User not found with email: {}", email);
            throw new UsernameNotFoundException("Користувача з email " + email + " не знайдено");
        }

        User user = userOpt.get();

        log.debug("Found user: {} with role: {}", user.getEmail(), user.getRole());

        // Create authorities
        String authority = "ROLE_" + user.getRole().name();

        // Create and return UserDetails
        org.springframework.security.core.userdetails.User userDetails = new org.springframework.security.core.userdetails.User(
                user.getEmail(),
                user.getPassword(),
                true, // enabled
                true, // accountNonExpired
                true, // credentialsNonExpired
                true, // accountNonLocked
                Collections.singletonList(new SimpleGrantedAuthority(authority)));

        return userDetails;
    }

}

