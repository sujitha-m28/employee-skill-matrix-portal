package com.skillmatrix.employee_skill_matrix.service;


import com.skillmatrix.employee_skill_matrix.entity.EmployeeSkill;
import com.skillmatrix.employee_skill_matrix.repository.EmployeeSkillRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeSkillService {

    @Autowired
    private EmployeeSkillRepository employeeSkillRepository;

    public EmployeeSkill assignSkill(EmployeeSkill employeeSkill) {
        return employeeSkillRepository.save(employeeSkill);
    }

    public List<EmployeeSkill> getAllAssignments() {
        return employeeSkillRepository.findAll();
    }

    public List<EmployeeSkill> getSkillsByEmployee(Long employeeId) {
        return employeeSkillRepository.findByEmployeeId(employeeId);
    }

    public void deleteAssignment(Long id) {
        employeeSkillRepository.deleteById(id);
    }
}
