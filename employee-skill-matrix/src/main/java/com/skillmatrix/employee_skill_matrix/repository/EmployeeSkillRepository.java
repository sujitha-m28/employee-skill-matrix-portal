package com.skillmatrix.employee_skill_matrix.repository;

import com.skillmatrix.employee_skill_matrix.entity.EmployeeSkill;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmployeeSkillRepository extends JpaRepository<EmployeeSkill, Long> {

    List<EmployeeSkill> findByEmployeeId(Long employeeId);

    List<EmployeeSkill> findBySkillId(Long skillId);

    long countByProficiencyNot(String proficiency);

    long countBySkillIdAndProficiencyNot(Long skillId, String proficiency);
}
