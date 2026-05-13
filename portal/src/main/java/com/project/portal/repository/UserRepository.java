package com.project.portal.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.project.portal.model.User;

public interface UserRepository extends JpaRepository<User, Long> {
    User findByEmail(String email);
}