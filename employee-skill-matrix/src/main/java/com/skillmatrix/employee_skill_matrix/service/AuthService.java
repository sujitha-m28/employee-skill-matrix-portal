package com.skillmatrix.employee_skill_matrix.service;

import com.skillmatrix.employee_skill_matrix.dto.UserResponse;
import com.skillmatrix.employee_skill_matrix.entity.User;
import com.skillmatrix.employee_skill_matrix.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    public User login(String username, String password) {

        User user = userRepository.findByUsername(username);

        if (user == null) {
            return null;
        }

        if (user.getPassword() == null) {
            return null;
        }

        if (!user.getPassword().equals(password)) {
            return null;
        }

        return user;
    }
}

