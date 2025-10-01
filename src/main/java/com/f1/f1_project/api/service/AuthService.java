package com.f1.f1_project.api.service;

import com.f1.f1_project.api.dto.AuthRequest;
import com.f1.f1_project.api.dto.AuthResponse;
import com.f1.f1_project.api.dto.RegisterRequest;

public interface AuthService {
    AuthResponse register(RegisterRequest request);
    AuthResponse login(AuthRequest request);
}