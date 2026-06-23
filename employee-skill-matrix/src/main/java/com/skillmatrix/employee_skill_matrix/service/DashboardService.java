package com.skillmatrix.employee_skill_matrix.service;

import com.skillmatrix.employee_skill_matrix.dto.DashboardStats;
import com.skillmatrix.employee_skill_matrix.repository.EmployeeRepository;
import com.skillmatrix.employee_skill_matrix.repository.EmployeeSkillRepository;
import com.skillmatrix.employee_skill_matrix.repository.SkillRepository;
import org.springframework.stereotype.Service;

@Service
public class DashboardService {

    private final EmployeeRepository employeeRepository;
    private final SkillRepository skillRepository;
    private final EmployeeSkillRepository employeeSkillRepository;

    public DashboardService(EmployeeRepository employeeRepository,
                            SkillRepository skillRepository,
                            EmployeeSkillRepository employeeSkillRepository) {

        this.employeeRepository = employeeRepository;
        this.skillRepository = skillRepository;
        this.employeeSkillRepository = employeeSkillRepository;
    }

    public DashboardStats getDashboardStats() {

        long totalEmployees = employeeRepository.count();
        long totalSkills = skillRepository.count();
        long totalAssignments = employeeSkillRepository.count();

        return new DashboardStats(
                totalEmployees,
                totalSkills,
                totalAssignments
        );
    }
}