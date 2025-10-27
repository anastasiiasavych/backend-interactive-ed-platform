package com.ed.your_safety_24.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import jakarta.annotation.PostConstruct;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Base64;
import java.util.Date;
import javax.crypto.spec.SecretKeySpec;

@Service
@RequiredArgsConstructor
@Component
public class JwtTokenProvider {

    @Value("${jwt.secret:}")
    private String secret;

    @Value("${jwt.expiration}")
    private long jwtExpirationInMs;

    private final UserDetailsService userDetailsService;

    private Key signingKey;

    @PostConstruct
    protected void init() {
        if (secret == null || secret.trim().isEmpty()) {
            // Generate new key if not provided in config
            signingKey = Keys.secretKeyFor(SignatureAlgorithm.HS512);
            // Log the key generation securely (only in development)
            String encodedKey = Base64.getEncoder().encodeToString(signingKey.getEncoded());
            // Don't log the secret in production - use environment variable instead
        } else {
            try {
                // First try to use the secret directly as a key
                if (secret.length() >= 32) { // Minimum key length for HS512
                    signingKey = new SecretKeySpec(secret.getBytes(StandardCharsets.UTF_8),
                            SignatureAlgorithm.HS512.getJcaName());
                } else {
                    // If the key is too short, use it to seed a new key
                    throw new IllegalArgumentException("Key is too short. Minimum length is 32 bytes.");
                }
            } catch (Exception e) {
                // Log error and regenerate key
                signingKey = Keys.secretKeyFor(SignatureAlgorithm.HS512);
            }
        }
    }

    public String generateToken(String username) {
        Date now = new Date();
        Date expiryDate = new Date(now.getTime() + jwtExpirationInMs);

        return Jwts.builder()
                .setSubject(username)
                .setIssuedAt(now)
                .setExpiration(expiryDate)
                .signWith(signingKey)
                .compact();
    }

    public String resolveToken(HttpServletRequest request) {
        String bearerToken = request.getHeader("Authorization");
        if (StringUtils.hasText(bearerToken) && bearerToken.startsWith("Bearer ")) {
            return bearerToken.substring(7);
        }
        return null;
    }

    public String getUsernameFromToken(String token) {
        Claims claims = Jwts.parserBuilder()
                .setSigningKey(signingKey)
                .build()
                .parseClaimsJws(token)
                .getBody();
        return claims.getSubject();
    }

    public boolean validateToken(String token) {
        try {
            Jwts.parserBuilder()
                    .setSigningKey(signingKey)
                    .build()
                    .parseClaimsJws(token);
            return true;
        } catch (JwtException e) {
            return false;
        }
    }

    public Authentication getAuthentication(String token) {
        UserDetails userDetails = userDetailsService.loadUserByUsername(getUsernameFromToken(token));
        return new UsernamePasswordAuthenticationToken(userDetails, "", userDetails.getAuthorities());
    }
}