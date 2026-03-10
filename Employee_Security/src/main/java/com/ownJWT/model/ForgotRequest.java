package com.ownJWT.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public class ForgotRequest {


    @NotBlank(message = "*Email is required")
    @Pattern(
            regexp = "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,6}$",
            message = "Invalid email format"
    )
    private String email;


    public String getEmail()
    { return email; }
    public void setEmail(String email) {
        this.email = email; }

}