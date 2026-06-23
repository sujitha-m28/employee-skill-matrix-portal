package com.skillmatrix.employee_skill_matrix.repository;

import com.skillmatrix.employee_skill_matrix.entity.Settings;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SettingsRepository extends JpaRepository<Settings, Long> {
}