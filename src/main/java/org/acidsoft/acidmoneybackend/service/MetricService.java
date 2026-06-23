package org.acidsoft.acidmoneybackend.service;

import org.acidsoft.acidmoneybackend.dto.DashboardSummaryDto;
import org.acidsoft.acidmoneybackend.dto.DauHistoryDto;
import org.acidsoft.acidmoneybackend.repository.LoginEventRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class MetricService {

    private final ActiveUserService activeUserService;
    private final LoginEventRepository loginEventRepository;

    public MetricService(ActiveUserService activeUserService, LoginEventRepository loginEventRepository) {
        this.activeUserService = activeUserService;
        this.loginEventRepository = loginEventRepository;
    }

    public DashboardSummaryDto getDashboardSummary() {
        LocalDate today = LocalDate.now();
        long dau = activeUserService.getDau(today);
        long mau = activeUserService.getMau(today);
        long totalLogins = loginEventRepository.count();

        return DashboardSummaryDto.builder()
                .dau(dau)
                .mau(mau)
                .totalLogins(totalLogins)
                .build();
    }

    public List<DauHistoryDto> getDauHistory(int limitDays) {
        List<DauHistoryDto> history = new ArrayList<>();
        LocalDate today = LocalDate.now();

        for (int i = limitDays - 1; i >= 0; i--) {
            LocalDate date = today.minusDays(i);
            long count = activeUserService.getDau(date);
            history.add(new DauHistoryDto(date, count));
        }

        return history;
    }
}
