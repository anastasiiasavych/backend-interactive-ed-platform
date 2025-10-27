package com.ed.your_safety_24.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import java.io.IOException;

public class JwtAuthFilter extends OncePerRequestFilter {
    private final JwtTokenProvider jwtTokenProvider;

    public JwtAuthFilter(JwtTokenProvider jwtTokenProvider) {
        this.jwtTokenProvider = jwtTokenProvider;
    }

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain) throws ServletException, IOException {

        
        if (request.getRequestURI().equals("/registration")) {
            filterChain.doFilter(request, response);
            return;
        }

        String token = jwtTokenProvider.resolveToken(request);
        System.out.println("[JWT FILTER] URI: " + request.getRequestURI());
        System.out.println("[JWT FILTER] Authorization header: " + request.getHeader("Authorization"));
        System.out.println("[JWT FILTER] Extracted token: " + token);

        if (token != null && jwtTokenProvider.validateToken(token)) {
            System.out.println("[JWT FILTER] Token valid, setting authentication");
            SecurityContextHolder.getContext()
                    .setAuthentication(jwtTokenProvider.getAuthentication(token));
        } else {
            System.out.println("[JWT FILTER] Token missing or invalid");
        }
        filterChain.doFilter(request, response);
    }
}
