package org.acidsoft.acidmoneybackend.service;

import org.acidsoft.acidmoneybackend.dto.LoginRequestDto;
import org.acidsoft.acidmoneybackend.dto.LoginResponseDto;
import org.acidsoft.acidmoneybackend.model.LoginEvent;
import org.acidsoft.acidmoneybackend.repository.LoginEventRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class LoginService {

    private final LoginEventRepository loginEventRepository;
    private final ActiveUserService activeUserService;

    public LoginService(LoginEventRepository loginEventRepository, ActiveUserService activeUserService) {
        this.loginEventRepository = loginEventRepository;
        this.activeUserService = activeUserService;
    }

    public LoginResponseDto processLogin(LoginRequestDto request, String ipAddress) {
        String userId = request.getUserId();
        String status = "SUCCESS";

        if (userId == null || userId.trim().isEmpty()) {
            status = "FAILED";
            userId = "UNKNOWN";
        }

        LocalDateTime now = LocalDateTime.now();

        // 1. Create and Save Audit Login Event
        LoginEvent event = LoginEvent.builder()
                .userId(userId)
                .status(status)
                .ipAddress(ipAddress)
                .deviceInfo(request.getDeviceInfo())
                .timestamp(now)
                .build();
        loginEventRepository.save(event);

        // 2. Log active user in the database
        if ("SUCCESS".equals(status)) {
            activeUserService.logActivity(userId);
        }

        return LoginResponseDto.builder()
                .userId(userId)
                .status(status)
                .timestamp(now)
                .build();
    }
}
