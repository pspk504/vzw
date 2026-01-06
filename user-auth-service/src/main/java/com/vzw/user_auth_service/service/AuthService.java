package com.vzw.user_auth_service.service;

import com.vzw.user_auth_service.web.dto.AuthResponse;
import com.vzw.user_auth_service.web.dto.LoginRequest;
import com.vzw.user_auth_service.web.dto.RegisterRequest;

public interface AuthService {
    AuthResponse register(RegisterRequest request);
    AuthResponse login(LoginRequest request);
}
