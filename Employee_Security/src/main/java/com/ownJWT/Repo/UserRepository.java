package com.ownJWT.Repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ownJWT.model.User;

public interface UserRepository extends JpaRepository<User, Integer> {

    // Check existing user
    boolean existsByEmail(String email);
    boolean existsByPhone(String phone);

    // Find user by email
    Optional<User> findByEmail(String email);

    //  For Forgot Password
    Optional<User> findByResetToken(String resetToken);

    // (Optional future use)
    Optional<User> findByPhone(String phone);
}