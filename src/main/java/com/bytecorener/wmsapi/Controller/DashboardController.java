package com.bytecorener.wmsapi.Controller;

import com.bytecorener.wmsapi.DTO.ApiResponse;
import com.bytecorener.wmsapi.DTO.DashboardSummaryDto;
import com.bytecorener.wmsapi.Service.DashboardService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/dashboard")
@RequiredArgsConstructor
@PreAuthorize("hasAnyRole('ADMIN','WAREHOUSE_MANAGER','WAREHOUSE_STAFF')")
public class DashboardController {
    private final DashboardService dashboardService;

    @GetMapping("/summary")
    public ApiResponse<DashboardSummaryDto> getSummary() {
        return ApiResponse.ok("Dashboard summary retrieved", dashboardService.getSummary());
    }
}
