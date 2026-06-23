package com.skillmatrix.employee_skill_matrix.service;

import com.skillmatrix.employee_skill_matrix.dto.EmployeeSkillReportDTO;

import java.util.List;

public interface ReportService {
    List<EmployeeSkillReportDTO> getEmployeeSkillReport();

}
