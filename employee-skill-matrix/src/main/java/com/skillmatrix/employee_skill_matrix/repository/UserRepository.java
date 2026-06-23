package com.skillmatrix.employee_skill_matrix.repository;

import com.skillmatrix.employee_skill_matrix.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {

    User findByUsername(String username);
}
