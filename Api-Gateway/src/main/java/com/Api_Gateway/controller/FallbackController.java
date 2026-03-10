package com.Api_Gateway.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class FallbackController {

    @GetMapping("/fallback/auth")
    public String authFallback() {
        return "Auth Service is currently unavailable.";
    }

    @GetMapping("/fallback/employee")
    public String employeeFallback() {
        return "Employee Service is currently unavailable.";
    }

    @GetMapping("/fallback/department")
    public String departmentFallback() {
        return "Department Service is currently unavailable.";
    }

    @GetMapping("/fallback/organization")
    public String organizationFallback() {
        return "Organization Service is currently unavailable.";
    }

    @GetMapping("/fallback/attendance")
    public String attendanceFallback() {
        return "Attendance Service is currently unavailable.";
    }

    @GetMapping("/fallback/payroll")
    public String payrollFallback() {
        return "Payroll Service is currently unavailable.";
    }
}