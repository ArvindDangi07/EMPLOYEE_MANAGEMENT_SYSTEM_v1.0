package com.Payroll.controller;

import com.Payroll.dto.SalaryStructureRequest;
import com.Payroll.exception.ResourceNotFoundException;
import com.Payroll.feign.EmployeeFeignClient;
import com.Payroll.model.SalaryStructure;
import com.Payroll.service.SalaryStructureService;
import feign.FeignException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/salary-structure/admin")
@PreAuthorize("hasAnyRole('ADMIN')")
public class SalaryStructureAdminController {

    @Autowired
    private SalaryStructureService service;


    // 1.HR creates or updates full salary structure

    @PostMapping
    public ResponseEntity<?> saveSalaryStructure(
            @RequestBody SalaryStructureRequest request) {


        // Basic validation
        if (request.getEmployeeId() == null || request.getEmployeeId().isEmpty()) {
            return ResponseEntity
                    .badRequest()
                    .body("Employee ID must not be empty");
        }

        if (request.getComponents() == null || request.getComponents().isEmpty()) {
            return ResponseEntity
                    .badRequest()
                    .body("Salary components list must not be empty");
        }

        String response = service.saveSalaryStructure(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }



     // 2.Delete salary structure (optional but professional)

    @DeleteMapping("/{employeeId}")
    public ResponseEntity<?> deleteSalaryStructure(
            @PathVariable String employeeId) {

        service.deleteSalaryStructure(employeeId);

        return ResponseEntity
                .ok("Salary structure deleted successfully for employee: " + employeeId);
    }
}
