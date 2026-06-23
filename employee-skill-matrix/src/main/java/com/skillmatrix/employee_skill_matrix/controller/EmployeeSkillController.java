package com.skillmatrix.employee_skill_matrix.controller;


import com.skillmatrix.employee_skill_matrix.entity.EmployeeSkill;
import com.skillmatrix.employee_skill_matrix.service.EmployeeSkillService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employee-skills")
@CrossOrigin(origins = "*")
public class EmployeeSkillController {

    @Autowired
    private EmployeeSkillService employeeSkillService;

    // Assign skill to employee
    @PostMapping
    public EmployeeSkill assign(@RequestBody EmployeeSkill employeeSkill) {
        return employeeSkillService.assignSkill(employeeSkill);
    }

    // Get all assignments
    @GetMapping
    public List<EmployeeSkill> getAll() {
        return employeeSkillService.getAllAssignments();
    }

    // Get skills of one employee
    @GetMapping("/employee/{employeeId}")
    public List<EmployeeSkill> getByEmployee(@PathVariable Long employeeId) {
        return employeeSkillService.getSkillsByEmployee(employeeId);
    }

    // Delete assignment
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        employeeSkillService.deleteAssignment(id);
        return "Assignment deleted successfully";
    }
}