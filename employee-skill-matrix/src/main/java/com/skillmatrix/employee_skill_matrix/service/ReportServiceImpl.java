package com.skillmatrix.employee_skill_matrix.service;

import com.skillmatrix.employee_skill_matrix.dto.EmployeeSkillReportDTO;
import com.skillmatrix.employee_skill_matrix.entity.Employee;
import com.skillmatrix.employee_skill_matrix.entity.EmployeeSkill;
import com.skillmatrix.employee_skill_matrix.entity.Skill;
import com.skillmatrix.employee_skill_matrix.repository.EmployeeRepository;
import com.skillmatrix.employee_skill_matrix.repository.EmployeeSkillRepository;
import com.skillmatrix.employee_skill_matrix.repository.SkillRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ReportServiceImpl implements ReportService {

    private final EmployeeRepository employeeRepository;
    private final SkillRepository skillRepository;
    private final EmployeeSkillRepository employeeSkillRepository;

    public ReportServiceImpl(
            EmployeeRepository employeeRepository,
            SkillRepository skillRepository,
            EmployeeSkillRepository employeeSkillRepository) {

        this.employeeRepository = employeeRepository;
        this.skillRepository = skillRepository;
        this.employeeSkillRepository = employeeSkillRepository;
    }

    @Override
    public List<EmployeeSkillReportDTO> getEmployeeSkillReport() {

        List<EmployeeSkill> mappings = employeeSkillRepository.findAll();

        List<EmployeeSkillReportDTO> report = new ArrayList<>();

        for (EmployeeSkill mapping : mappings) {

            Employee employee = mapping.getEmployee();
            Skill skill = mapping.getSkill();

            if (employee != null && skill != null) {

                report.add(new EmployeeSkillReportDTO(
                        employee.getName(),
                        employee.getDepartment(),
                        skill.getSkillName(),
                        mapping.getProficiency()
                ));
            }

        }

        return report;
    }
}