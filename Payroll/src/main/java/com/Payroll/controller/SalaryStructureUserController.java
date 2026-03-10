package com.Payroll.controller;

import com.Payroll.model.SalaryStructure;
import com.Payroll.service.SalaryStructureService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/salary-structure/user")
@PreAuthorize("hasAnyRole('ADMIN','USER')")
public class SalaryStructureUserController {

    @Autowired
    private SalaryStructureService service;


     // 1.Fetch salary structure by employeeId

    @GetMapping("/{employeeId}")
    public ResponseEntity<?> getSalaryStructure(
            @PathVariable String employeeId) {

        List<SalaryStructure> structure =
                service.getSalaryStructure(employeeId);

        if (structure == null || structure.isEmpty()) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("No salary structure found for employee: " + employeeId);
        }

        return ResponseEntity.ok(structure);
    }

}
