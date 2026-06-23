package com.skillmatrix.employee_skill_matrix.dto;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DashboardStats {
    private long totalEmployees;
    private long totalSkills;
    private long totalAssignments;
}
