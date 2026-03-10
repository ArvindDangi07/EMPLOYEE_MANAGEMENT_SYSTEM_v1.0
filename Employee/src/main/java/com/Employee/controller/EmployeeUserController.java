package com.Employee.controller;

import com.Employee.model.Employee;
import com.Employee.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/employee/user")
@PreAuthorize("hasAnyRole('ADMIN','USER')")
public class EmployeeUserController {

    @Autowired
    private EmployeeService employeeService;

    // 1.get single employee
    @GetMapping("/get/{id}")
    public ResponseEntity<Employee> getEmployeeById(
            @PathVariable("id") String employeeId) {

        return ResponseEntity.ok(
                employeeService.getEmployeeByEmployeeId(employeeId)
        );
    }
}