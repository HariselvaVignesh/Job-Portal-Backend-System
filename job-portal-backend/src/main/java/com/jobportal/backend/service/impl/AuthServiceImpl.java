package com.jobportal.backend.service.impl;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.jobportal.backend.dto.request.LoginRequest;
import com.jobportal.backend.dto.request.RegisterRequest;
import com.jobportal.backend.dto.response.JwtResponse;
import com.jobportal.backend.entity.Role;
import com.jobportal.backend.entity.User;
import com.jobportal.backend.exception.UnauthorizedException;
import com.jobportal.backend.repository.UserRepository;
import com.jobportal.backend.security.JwtTokenProvider;
import com.jobportal.backend.service.AuthService;

@Service
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtTokenProvider jwtTokenProvider;

    public AuthServiceImpl(UserRepository userRepository,
                           PasswordEncoder passwordEncoder,
                           AuthenticationManager authenticationManager,
                           JwtTokenProvider jwtTokenProvider) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.jwtTokenProvider = jwtTokenProvider;
    }

    @Override
    public String register(RegisterRequest request) {
        System.out.println("AuthService - Register called");
        
        // 1. Check email exists
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new UnauthorizedException("Email already registered");
        }
        
        // 2. SIMPLE ROLE HANDLING - Accept any string
        String roleStr = request.getRole();
        Role role;
        
        if (roleStr == null || roleStr.trim().isEmpty()) {
            role = Role.USER;
        } else if (roleStr.equalsIgnoreCase("EMPLOYER")) {
            role = Role.EMPLOYER;
        } else if (roleStr.equalsIgnoreCase("ADMIN")) {
            role = Role.USER; // Don't allow ADMIN
        } else {
            role = Role.USER; // Default
        }
        
        System.out.println("Setting role to: " + role);
        
        // 3. Create user
        User user = new User(
            request.getName(),
            request.getEmail(),
            passwordEncoder.encode(request.getPassword()),
            role
        );
        
        userRepository.save(user);
        return role + " registered successfully";
    }



    @Override
    public JwtResponse login(LoginRequest request) {

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getEmail(),
                        request.getPassword()
                )
        );

        String token = jwtTokenProvider.generateToken(request.getEmail());

        return new JwtResponse(token);
    }
}