package com.andy.movies_service.util;

import com.andy.movies_service.entity.User;
import com.andy.movies_service.entity.enums.Roles;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@Component
public class JwtUtils {
    private Key EncodedKey() {
        byte[] SECRET_KEY = "a7cbab1e-ed55-4043-b90c-f7388391f068".getBytes();
        return Keys.hmacShaKeyFor(SECRET_KEY);
    }

    public String generateToken(User user) {

        int EXPIRATION = 1000 * 60 * 60 * 24;
        Map<String, Object> claims = new HashMap<>();
        claims.put("id", user.getId());
        claims.put("email", user.getEmail());
        claims.put("username", user.getUsername());
        claims.put("role", user.getRole());

        return Jwts.builder()
                .setClaims(claims)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() * EXPIRATION))
                .signWith(EncodedKey(), SignatureAlgorithm.HS256)
                .compact();
    }

    private Claims getClaims(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(EncodedKey())
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    public String extractUsername(String token) {
        return getClaims(token).get("username", String.class);
    }

    public Map<String, Object> extractClaims(String token) {
        Long id = getClaims(token).get("id", Long.class);
        String username = getClaims(token).get("username", String.class);
        String email = getClaims(token).get("email", String.class);
        String role = getClaims(token).get("role", String.class);

        Map<String, Object> claims = new HashMap<>();
        claims.put("id", id);
        claims.put("username", username);
        claims.put("email", email);
        claims.put("role", role);

        return claims;
    }

    public boolean isTokenExpired(String token) {
        return getClaims(token).getExpiration().before(new Date());
    }
}
