
package com.ownJWT.service;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.time.LocalDateTime;
import java.util.Base64;
import java.util.Optional;

import jakarta.mail.MessagingException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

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

    private final SecureRandom secureRandom = new SecureRandom();


    // Generate secure random token
    private String generateToken() {

        byte[] randomBytes = new byte[32];

        secureRandom.nextBytes(randomBytes);

        return Base64.getUrlEncoder()
                .withoutPadding()
                .encodeToString(randomBytes);
    }


    // Generate SHA-256 hash of token
    private String hashToken(String token) {

        try {

            MessageDigest digest =
                    MessageDigest.getInstance("SHA-256");

            byte[] hash = digest.digest(
                    token.getBytes(StandardCharsets.UTF_8)
            );

            return Base64.getUrlEncoder()
                    .withoutPadding()
                    .encodeToString(hash);

        } catch (NoSuchAlgorithmException e) {

            throw new IllegalStateException(
                    "SHA-256 algorithm not available", e
            );
        }
    }


    // 1. Forgot Password
    @Transactional
    public void sendResetLink(String email)
            throws MessagingException {

        Optional<User> optionalUser =
                userRepository.findByEmail(email);

        // Generic response to avoid revealing whether
        // an email address is registered.
        if (optionalUser.isEmpty()) {
            return;
        }

        User user = optionalUser.get();

        // Generate original token
        String token = generateToken();

        // Store only SHA-256 hash in database
        String hashedToken = hashToken(token);

        user.setResetToken(hashedToken);

        // Token expires after 15 minutes
        user.setResetTokenExpiry(
                LocalDateTime.now().plusMinutes(15)
        );

        userRepository.save(user);

        // Send original token through email
        String resetLink =
                "http://localhost:8080/auth/reset-password?token="
                        + token;

        emailService.sendResetEmail(
                user.getEmail(),
                resetLink
        );
    }


    // 2. Reset Password
    @Transactional
    public boolean resetPassword(
            String token,
            String newPassword) {

        // Validate input
        if (token == null || token.isBlank()
                || newPassword == null || newPassword.isBlank()) {

            return false;
        }

        // Hash received token
        String hashedToken = hashToken(token);

        // Find user using hashed token
        Optional<User> optionalUser =
                userRepository.findByResetToken(hashedToken);

        if (optionalUser.isEmpty()) {
            return false;
        }

        User user = optionalUser.get();

        // Check token expiry
        if (user.getResetTokenExpiry() == null
                || user.getResetTokenExpiry()
                .isBefore(LocalDateTime.now())) {

            // Clear expired token
            user.setResetToken(null);
            user.setResetTokenExpiry(null);

            userRepository.save(user);

            return false;
        }

        // Encrypt new password
        user.setPassword(
                passwordEncoder.encode(newPassword)
        );

        // Invalidate reset token after successful use
        user.setResetToken(null);
        user.setResetTokenExpiry(null);

        userRepository.save(user);

        return true;
    }
}
```