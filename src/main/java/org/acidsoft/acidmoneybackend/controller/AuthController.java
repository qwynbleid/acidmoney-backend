package org.acidsoft.acidmoneybackend.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import org.acidsoft.acidmoneybackend.dto.LoginRequestDto;
import org.acidsoft.acidmoneybackend.dto.LoginResponseDto;
import org.acidsoft.acidmoneybackend.service.LoginService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@Tag(name = "Mobile App Client Integration", description = "APIs invoked by the mobile application to sync and notify activity events.")
public class AuthController {

    private final LoginService loginService;

    public AuthController(LoginService loginService) {
        this.loginService = loginService;
    }

    @PostMapping("/record-login")
    @Operation(summary = "Record Mobile Login Event", description = "Logs when a user opens/logs into the mobile app to populate Daily Active User (DAU) / Monthly Active User (MAU) stats and log audit events.")
    public ResponseEntity<LoginResponseDto> recordLogin(@RequestBody LoginRequestDto request, HttpServletRequest servletRequest) {
        String ipAddress = getClientIp(servletRequest);
        LoginResponseDto response = loginService.processLogin(request, ipAddress);
        return ResponseEntity.ok(response);
    }

    private String getClientIp(HttpServletRequest request) {
        String xfHeader = request.getHeader("X-Forwarded-For");
        if (xfHeader == null || xfHeader.isEmpty()) {
            return request.getRemoteAddr();
        }
        return xfHeader.split(",")[0].trim();
    }
}
