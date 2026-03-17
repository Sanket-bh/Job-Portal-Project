package com.project.jobPortal.repository;

import com.project.jobPortal.entity.Role;
import com.project.jobPortal.entity.User;
import com.project.jobPortal.enums.UserRole;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByEmail(String email);

    boolean existsByEmail(String email);
    List<User> findByRole(UserRole role);

}
