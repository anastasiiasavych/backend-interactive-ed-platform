package com.ed.your_safety_24.config;

import com.ed.your_safety_24.security.JwtAuthFilter;
import com.ed.your_safety_24.security.JwtTokenProvider;
import org.springframework.http.HttpMethod;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import static org.springframework.security.config.Customizer.withDefaults;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import java.util.Arrays;
import lombok.RequiredArgsConstructor;
import jakarta.servlet.Filter;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class SecurityConfig {

        private final JwtTokenProvider jwtTokenProvider;

        // API security: тільки JWT/basic, без formLogin, повертає 401 з JSON
        @Bean
        public CorsConfigurationSource corsConfigurationSource() {
                CorsConfiguration configuration = new CorsConfiguration();

                // Development: Allow localhost only
                configuration.setAllowedOrigins(Arrays.asList("http://localhost:3000", "http://localhost:8081"));

                // Production: Uncomment and specify your frontend URL
                // configuration.setAllowedOrigins(Arrays.asList("https://your-safety-24.com"));

                configuration.setAllowedMethods(Arrays.asList("GET", "POST", "PUT", "PATCH", "DELETE", "OPTIONS"));
                configuration.setAllowedHeaders(Arrays.asList("Authorization", "Content-Type", "X-Requested-With"));
                configuration.setExposedHeaders(Arrays.asList("Authorization", "authorization", "Content-Type"));
                configuration.setAllowCredentials(true);
                configuration.setMaxAge(3600L);

                UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
                source.registerCorsConfiguration("/**", configuration);
                return source;
        }

        @Bean
        @org.springframework.core.annotation.Order(1)
        public SecurityFilterChain apiSecurityFilterChain(HttpSecurity http) throws Exception {
                http
                                .cors(cors -> cors.configurationSource(corsConfigurationSource()))
                                .securityMatcher("/api/**")
                                .csrf(csrf -> csrf.disable())
                                .cors(withDefaults())
                                .sessionManagement(session -> session
                                                .sessionCreationPolicy(SessionCreationPolicy.IF_REQUIRED))
                                .authorizeHttpRequests(auth -> auth
                                                .requestMatchers("/api/auth/login-rest").permitAll()
                                                .requestMatchers("/api/auth/login").permitAll()
                                                .requestMatchers("/api/auth/register").permitAll()
                                                .requestMatchers("/api/auth/test").permitAll()
                                                .requestMatchers("/api/auth/**").permitAll()
                                                .requestMatchers("/api/courses").permitAll()
                                                .requestMatchers("/api/lessons").permitAll()
                                                .requestMatchers("/api/lessons/**").permitAll()
                                                .requestMatchers(HttpMethod.OPTIONS, "/api/lessons", "/api/lessons/**")
                                                .permitAll()
                                                .requestMatchers(HttpMethod.PUT, "/api/user/profile").authenticated()
                                                .requestMatchers(HttpMethod.GET, "/api/user/profile").authenticated()
                                                .requestMatchers("/api/user/memories").authenticated()
                                                .anyRequest().permitAll())
                                .exceptionHandling(exception -> exception
                                                .authenticationEntryPoint((request, response, authException) -> {
                                                        response.setContentType("application/json");
                                                        response.setStatus(401);
                                                        response.getWriter().write(
                                                                        String.format("{\"error\": \"%s\"}",
                                                                                        authException.getMessage() != null
                                                                                                        ? authException.getMessage()
                                                                                                        : "Unauthorized"));
                                                })
                                                .accessDeniedHandler((request, response, accessDeniedException) -> {
                                                        response.setContentType("application/json");
                                                        response.setStatus(403);
                                                        response.getWriter().write(
                                                                        String.format("{\"error\": \"%s\"}",
                                                                                        accessDeniedException
                                                                                                        .getMessage() != null
                                                                                                                        ? accessDeniedException
                                                                                                                                        .getMessage()
                                                                                                                        : "Forbidden"));
                                                }))
                                .formLogin(form -> form.disable())
                                .httpBasic(withDefaults())
                                .addFilterBefore(jwtAuthFilter(), UsernamePasswordAuthenticationFilter.class);
                return http.build();
        }

        // UI security: formLogin, як було
        @Bean
        @org.springframework.core.annotation.Order(2)
        public SecurityFilterChain formLoginSecurityFilterChain(HttpSecurity http) throws Exception {
                http
                                .cors(cors -> cors.configurationSource(corsConfigurationSource()))
                                .securityMatcher("/**")
                                .csrf(csrf -> csrf.disable())
                                .authorizeHttpRequests(auth -> auth
                                                .requestMatchers("/").permitAll()
                                                .requestMatchers("/index.html").permitAll()
                                                .requestMatchers("/login").permitAll()
                                                .requestMatchers("/registration").permitAll()
                                                .requestMatchers("/css/**", "/js/**", "/images/**").permitAll()
                                                // НЕ permitAll для /api/auth/**, /api/auth/login, /api/auth/test!
                                                .anyRequest().authenticated())
                                .sessionManagement(session -> session
                                                .sessionCreationPolicy(SessionCreationPolicy.IF_REQUIRED))
                                .exceptionHandling(exception -> exception
                                                .authenticationEntryPoint((request, response, authException) -> {
                                                        response.setContentType("application/json");
                                                        response.setStatus(401);
                                                        response.getWriter()
                                                                        .write("{\"error\": \"Unauthorized (UI)\"}");
                                                }))
                                .formLogin(form -> form
                                                .loginPage("/login")
                                                .defaultSuccessUrl("/courses", true)
                                                .permitAll())
                                .logout(logout -> logout
                                                .logoutSuccessUrl("/login?logout")
                                                .permitAll())
                                .addFilterBefore(jwtAuthFilter(), UsernamePasswordAuthenticationFilter.class);
                return http.build();
        }

        @Bean
        public PasswordEncoder passwordEncoder() {
                return new BCryptPasswordEncoder();
        }

        @Bean
        public Filter jwtAuthFilter() {
                return new JwtAuthFilter(jwtTokenProvider);
        }

        @Bean
        public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
                return config.getAuthenticationManager();
        }
}
