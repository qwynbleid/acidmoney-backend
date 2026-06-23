package org.acidsoft.acidmoneybackend.service;

import org.acidsoft.acidmoneybackend.dto.AdminLoginRequestDto;
import org.acidsoft.acidmoneybackend.dto.AdminLoginResponseDto;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class AdminAuthService {

    @Value("${admin.security.username}")
    private String adminUsername;

    @Value("${admin.security.password}")
    private String adminPassword;

    private final Set<String> activeTokens = Collections.newSetFromMap(new ConcurrentHashMap<>());

    public AdminLoginResponseDto authenticate(AdminLoginRequestDto request) {
        if (adminUsername.equals(request.getUsername()) && adminPassword.equals(request.getPassword())) {
            String token = UUID.randomUUID().toString();
            activeTokens.add(token);
            return new AdminLoginResponseDto(token);
        }
        throw new IllegalArgumentException("Invalid admin username or password");
    }

    public boolean validateToken(String token) {
        if (token == null) {
            return false;
        }
        return activeTokens.contains(token);
    }

    public void logout(String token) {
        if (token != null) {
            activeTokens.remove(token);
        }
    }
}
