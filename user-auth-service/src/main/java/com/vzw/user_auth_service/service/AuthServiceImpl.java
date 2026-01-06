package com.vzw.user_auth_service.service;

import com.vzw.user_auth_service.domain.User;
import com.vzw.user_auth_service.exception.BusinessException;
import com.vzw.user_auth_service.repository.UserRepository;
import com.vzw.user_auth_service.security.JwtService;
import com.vzw.user_auth_service.web.dto.AuthResponse;
import com.vzw.user_auth_service.web.dto.LoginRequest;
import com.vzw.user_auth_service.web.dto.RegisterRequest;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthServiceImpl implements AuthService {

    private final UserRepository repo;
    private final JwtService jwt;
    private final PasswordEncoder encoder = new BCryptPasswordEncoder();

    public AuthServiceImpl(UserRepository repo, JwtService jwt) {
        this.repo = repo;
        this.jwt = jwt;
    }

    @Override
    public AuthResponse register(RegisterRequest req) {

        if (repo.findByEmail(req.getEmail()).isPresent()) {
            throw new BusinessException("User already exists");
        }

        User user = new User();
        user.setEmail(req.getEmail());
        user.setPassword(encoder.encode(req.getPassword()));

        repo.save(user);

        return new AuthResponse(jwt.generateToken(user.getEmail(), user.getRole().name()));
    }

    @Override
    public AuthResponse login(LoginRequest req) {

        User user = repo.findByEmail(req.getEmail())
                .orElseThrow(() -> new BusinessException("Invalid credentials"));

        if (!encoder.matches(req.getPassword(), user.getPassword())) {
            throw new BusinessException("Invalid credentials");
        }

        return new AuthResponse(jwt.generateToken(user.getEmail(), user.getRole().name()));
    }
}

