package com.skillmatrix.employee_skill_matrix.repository;

import com.skillmatrix.employee_skill_matrix.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {
}
