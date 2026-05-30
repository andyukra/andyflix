package com.andy.movies_service.controller;

import com.andy.movies_service.dto.LoginDto;
import com.andy.movies_service.dto.RegisterDto;
import com.andy.movies_service.entity.User;
import com.andy.movies_service.entity.enums.Roles;
import com.andy.movies_service.repository.UserRepository;
import com.andy.movies_service.util.JwtUtils;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("/auth")
public class AuthController {

    private final UserRepository userRepository;
    private final AuthenticationManager authenticationManager;
    private final JwtUtils jwtUtils;
    private final PasswordEncoder passwordEncoder;

    @PostMapping("/signup")
    public ResponseEntity<Void> register(@RequestBody @Valid RegisterDto register) {
        User newUser = User.builder()
                .username(register.username())
                .password(passwordEncoder.encode(register.password()))
                .email(register.email())
                .role(Roles.USER)
                .build();

        userRepository.save(newUser);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/signin")
    public ResponseEntity<Map<String, Object>> login(@RequestBody @Valid LoginDto login) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        login.username(),
                        login.password()
                )
        );
        User user = userRepository.findByUsernameIgnoreCase(login.username())
                .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado: " + login.username()));

        String token = jwtUtils.generateToken(user);
        Map<String, Object> claims = jwtUtils.extractClaims(token);
        claims.put("token", token);

        return ResponseEntity.ok(claims);
    }
}