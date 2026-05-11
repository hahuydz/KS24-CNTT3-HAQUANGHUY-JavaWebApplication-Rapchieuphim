package com.example.cinemabooking.repository;

import com.example.cinemabooking.entity.User;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface UserRepository
        extends JpaRepository<User, Long> {

    User findByUsername(String username);

    boolean existsByUsername(String username);

    boolean existsByEmail(String email);

    List<User> findByRole(String role);

    User findByEmail(String email);
}