package com.skillmatrix.employee_skill_matrix.controller;

import com.skillmatrix.employee_skill_matrix.dto.DashboardStats;
import com.skillmatrix.employee_skill_matrix.service.DashboardService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/dashboard")
@CrossOrigin(origins = "*")
public class DashboardController {

    private final DashboardService dashboardService;

    public DashboardController(DashboardService dashboardService) {
        this.dashboardService = dashboardService;
    }

    @GetMapping("/stats")
    public DashboardStats getStats() {
        return dashboardService.getDashboardStats();
    }
}