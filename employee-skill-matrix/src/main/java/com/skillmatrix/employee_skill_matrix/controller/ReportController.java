package com.skillmatrix.employee_skill_matrix.controller;

import com.skillmatrix.employee_skill_matrix.dto.EmployeeSkillReportDTO;
import com.skillmatrix.employee_skill_matrix.service.ReportService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reports")
@CrossOrigin(origins = "http://localhost:4200")
public class ReportController {

    private final ReportService reportService;

    public ReportController(ReportService reportService) {
        this.reportService = reportService;
    }

    @GetMapping("/employee-skills")
    public List<EmployeeSkillReportDTO> getEmployeeSkillReport() {
        return reportService.getEmployeeSkillReport();
    }
}