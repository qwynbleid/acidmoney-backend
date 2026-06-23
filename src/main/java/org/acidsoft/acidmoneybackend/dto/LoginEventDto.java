package org.acidsoft.acidmoneybackend.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LoginEventDto {
    private Long id;
    private String userId;
    private String status;
    private String ipAddress;
    private String deviceInfo;
    private LocalDateTime timestamp;
}
