package org.acidsoft.acidmoneybackend.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.acidsoft.acidmoneybackend.dto.DashboardSummaryDto;
import org.acidsoft.acidmoneybackend.dto.DauHistoryDto;
import org.acidsoft.acidmoneybackend.dto.LoginEventDto;
import org.acidsoft.acidmoneybackend.mapper.LoginEventMapper;
import org.acidsoft.acidmoneybackend.repository.LoginEventRepository;
import org.acidsoft.acidmoneybackend.service.MetricService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
@Tag(name = "Admin Panel Management", description = "Secured endpoints for retrieving metrics summaries, historical active usage graphs, and login audit trails.")
public class AdminController {

    private final MetricService metricService;
    private final LoginEventRepository loginEventRepository;

    public AdminController(MetricService metricService, LoginEventRepository loginEventRepository) {
        this.metricService = metricService;
        this.loginEventRepository = loginEventRepository;
    }

    @GetMapping("/metrics/summary")
    @Operation(summary = "Get Dashboard Summary Metrics", description = "Retrieves current active user metrics: Total Logins count, Daily Active Users (DAU), and Monthly Active Users (MAU). Requires Bearer session token.")
    public ResponseEntity<DashboardSummaryDto> getSummary() {
        return ResponseEntity.ok(metricService.getDashboardSummary());
    }

    @GetMapping("/metrics/dau-history")
    @Operation(summary = "Get Daily Active User (DAU) History Graph Data", description = "Retrieves active user counts for each day over the past N days to render active usage trends. Requires Bearer session token.")
    public ResponseEntity<List<DauHistoryDto>> getDauHistory(
            @RequestParam(value = "days", defaultValue = "30") @Parameter(description = "Number of historical days to fetch (default is 30)") int days) {
        return ResponseEntity.ok(metricService.getDauHistory(days));
    }

    @GetMapping("/logs/logins")
    @Operation(summary = "Get Paginated Login Audit Trail", description = "Retrieves user login audit logs in paginated format. Requires Bearer session token.")
    public ResponseEntity<Page<LoginEventDto>> getLoginLogs(
            @RequestParam(value = "page", defaultValue = "0") @Parameter(description = "Zero-indexed page number (default is 0)") int page,
            @RequestParam(value = "size", defaultValue = "20") @Parameter(description = "Page size number of records (default is 20)") int size) {
        PageRequest pageRequest = PageRequest.of(page, size, Sort.by("timestamp").descending());
        Page<LoginEventDto> logs = loginEventRepository.findAll(pageRequest)
                .map(LoginEventMapper::toDto);
        return ResponseEntity.ok(logs);
    }
}
