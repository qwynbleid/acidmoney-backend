package org.acidsoft.acidmoneybackend.mapper;

import org.acidsoft.acidmoneybackend.dto.LoginEventDto;
import org.acidsoft.acidmoneybackend.model.LoginEvent;

public class LoginEventMapper {

    public static LoginEventDto toDto(LoginEvent event) {
        if (event == null) {
            return null;
        }

        return LoginEventDto.builder()
                .id(event.getId())
                .userId(event.getUserId())
                .status(event.getStatus())
                .ipAddress(event.getIpAddress())
                .deviceInfo(event.getDeviceInfo())
                .timestamp(event.getTimestamp())
                .build();
    }
}
