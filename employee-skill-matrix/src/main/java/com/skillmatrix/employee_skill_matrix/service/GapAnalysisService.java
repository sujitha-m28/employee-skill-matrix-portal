package com.skillmatrix.employee_skill_matrix.service;

import com.skillmatrix.employee_skill_matrix.dto.DepartmentCoverage;
import com.skillmatrix.employee_skill_matrix.entity.Employee;
import com.skillmatrix.employee_skill_matrix.repository.EmployeeRepository;
import com.skillmatrix.employee_skill_matrix.repository.EmployeeSkillRepository;
import com.skillmatrix.employee_skill_matrix.repository.SkillRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class GapAnalysisService {

    private final EmployeeRepository employeeRepo;
    private final SkillRepository skillRepo;
    private final EmployeeSkillRepository empSkillRepo;

    public GapAnalysisService(EmployeeRepository employeeRepo,
                              SkillRepository skillRepo,
                              EmployeeSkillRepository empSkillRepo) {
        this.employeeRepo = employeeRepo;
        this.skillRepo = skillRepo;
        this.empSkillRepo = empSkillRepo;
    }

    // =========================
    // OVERALL COVERAGE
    // =========================
    public double getOverallCoverage() {

        long totalRecords = empSkillRepo.count();

        if (totalRecords == 0) return 0;

        long covered = empSkillRepo.findAll()
                .stream()
                .filter(es -> es.getProficiency() != null)
                .filter(es -> !"BEGINNER".equalsIgnoreCase(es.getProficiency()))
                .count();

        return (double) covered / totalRecords * 100;
    }

    // =========================
    // DEPARTMENT COVERAGE
    // =========================
    public List<DepartmentCoverage> getDepartmentCoverage() {

        List<Employee> employees = employeeRepo.findAll();

        Map<String, List<Employee>> grouped =
                employees.stream()
                        .collect(Collectors.groupingBy(Employee::getDepartment));

        List<DepartmentCoverage> result = new ArrayList<>();

        for (String dept : grouped.keySet()) {

            List<Employee> deptEmployees = grouped.get(dept);

            // total assigned skills in department
            long totalAssignedSkills = deptEmployees.stream()
                    .mapToLong(emp ->
                            empSkillRepo.findByEmployeeId(emp.getId()).size()
                    )
                    .sum();

            // covered skills (Intermediate + Expert)
            long covered = deptEmployees.stream()
                    .flatMap(emp ->
                            empSkillRepo.findByEmployeeId(emp.getId()).stream()
                    )
                    .filter(es -> es.getProficiency() != null)
                    .filter(es -> !"BEGINNER".equalsIgnoreCase(es.getProficiency()))
                    .count();

            double percent = totalAssignedSkills == 0
                    ? 0
                    : (double) covered / totalAssignedSkills * 100;

            DepartmentCoverage dc = new DepartmentCoverage();
            dc.setDepartment(dept);
            dc.setCoveredPercent(percent);
            dc.setGapPercent(100 - percent);

            result.add(dc);
        }

        return result;
    }
}