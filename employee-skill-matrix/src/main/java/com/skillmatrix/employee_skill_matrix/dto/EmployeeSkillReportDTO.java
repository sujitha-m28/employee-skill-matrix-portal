package com.skillmatrix.employee_skill_matrix.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EmployeeSkillReportDTO {

    private String employeeName;
    private String department;
    private String skillName;
    private String proficiency;
}