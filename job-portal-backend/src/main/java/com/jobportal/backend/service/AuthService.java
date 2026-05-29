package com.jobportal.backend.service;

import com.jobportal.backend.dto.request.LoginRequest;
import com.jobportal.backend.dto.request.RegisterRequest;
import com.jobportal.backend.dto.response.JwtResponse;

public interface AuthService {

    JwtResponse login(LoginRequest request);

    String register(RegisterRequest request);
}
