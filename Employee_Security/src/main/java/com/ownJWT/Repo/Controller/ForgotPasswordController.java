package com.ownJWT.Repo.Controller;

import com.ownJWT.model.ForgotRequest;
import com.ownJWT.model.ResetPasswordRequest;
import jakarta.mail.MessagingException;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.ownJWT.service.ForgotPasswordService;

@RestController
@RequestMapping("/auth")
public class ForgotPasswordController {

    @Autowired
    private ForgotPasswordService forgotPasswordService;

    // Forgot Password
    @PostMapping("/forgot-password")
    public ResponseEntity<?> forgotPassword(@Valid @RequestBody ForgotRequest request) throws MessagingException {

        forgotPasswordService.sendResetLink(request.getEmail());

        return ResponseEntity.ok(
                "If account exists, reset link sent.");
    }

    // Reset Password
    @PostMapping("/reset-password")
    public ResponseEntity<?> resetPassword( @Valid @RequestBody ResetPasswordRequest request) {

        boolean success = forgotPasswordService.resetPassword(
                request.getToken(),
                request.getNewPassword()
        );

        if (!success) {
            return ResponseEntity.badRequest()
                    .body("Invalid or expired token");
        }

        return ResponseEntity.ok("Password updated successfully");
    }
}