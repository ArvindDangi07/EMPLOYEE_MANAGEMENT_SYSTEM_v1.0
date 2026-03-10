package com.ownJWT.service;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

import jakarta.mail.MessagingException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.ownJWT.Repo.UserRepository;
import com.ownJWT.model.User;

@Service
public class ForgotPasswordService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private EmailService emailService;

    // 1 Forgot Password
    public void sendResetLink(String email) throws MessagingException {

        Optional<User> optionalUser = userRepository.findByEmail(email);

        if (optionalUser.isEmpty()) {
            return; // Always generic response
        }

        User user = optionalUser.get();

        String token = UUID.randomUUID().toString();
        String hashedToken = passwordEncoder.encode(token);

        user.setResetToken(passwordEncoder.encode(token));
        user.setResetTokenExpiry(LocalDateTime.now().plusMinutes(15));

        userRepository.save(user);

        String resetLink = "http://localhost:8080/auth/reset-password?token=" + token;

        //  Send Real Email
        emailService.sendResetEmail(user.getEmail(), resetLink);
    }

    // 2️ Reset Password
    public boolean resetPassword(String token, String newPassword) {

        Optional<User> optionalUser = userRepository.findByResetToken(token);

        if (optionalUser.isEmpty()) {
            return false;
        }

        User user = optionalUser.get();

        if (user.getResetTokenExpiry().isBefore(LocalDateTime.now())) {
            return false;
        }

        user.setPassword(passwordEncoder.encode(newPassword));
        user.setResetToken(null);
        user.setResetTokenExpiry(null);

        userRepository.save(user);

        return true;
    }
}