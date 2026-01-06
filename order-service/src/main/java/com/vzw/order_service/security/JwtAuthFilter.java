package com.vzw.order_service.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;

@Component
public class JwtAuthFilter extends OncePerRequestFilter {

    private final JwtService jwtService;

    public JwtAuthFilter(JwtService jwtService) {
        this.jwtService = jwtService;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain chain)
            throws ServletException, IOException {

        String header = request.getHeader("Authorization");

        // 1️⃣ Missing or invalid Authorization header
        if (header == null || !header.startsWith("Bearer ")) {
            response.setStatus(HttpStatus.UNAUTHORIZED.value());
            return;
        }

        // 2️⃣ Extract token (VERY IMPORTANT)
        String token = header.substring(7);

        // 3️⃣ Validate token
        if (!jwtService.validate(token)) {
            response.setStatus(HttpStatus.UNAUTHORIZED.value());
            return;
        }

        // 4️⃣ Extract user identity
        String userEmail = jwtService.extractEmail(token);

        // 5️⃣ Tell Spring Security the user is authenticated ✅
        UsernamePasswordAuthenticationToken authentication =
                new UsernamePasswordAuthenticationToken(
                        userEmail,
                        null,
                        List.of()   // authorities (empty for now)
                );

        SecurityContextHolder.getContext().setAuthentication(authentication);

        // 6️⃣ Also attach to request (for controller/service usage)
        request.setAttribute("userEmail", userEmail);

        // 7️⃣ Continue request
        chain.doFilter(request, response);
    }
}
