package com.Payroll.controller;

import com.Payroll.model.EmployeePayroll;
import com.Payroll.service.PayrollService;
import com.Payroll.service.PayslipService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/payroll/user")
@PreAuthorize("hasAnyRole('ADMIN','USER')")
public class PayrollUserController {

    @Autowired
    private PayrollService payrollService;

    @Autowired
    private PayslipService payslipService;

    // 1.generate net payroll
    @PostMapping("/generate/{empId}/{month}/{year}")
    public ResponseEntity<EmployeePayroll> generate(
            @PathVariable String empId,
            @PathVariable int month,
            @PathVariable int year
    ) {
        return ResponseEntity.ok(
                payrollService.generatePayroll(empId, month, year)
        );
    }


    // 2.get history
    @GetMapping("/{empId}")
    public ResponseEntity<List<EmployeePayroll>> getEmployee(
            @PathVariable String empId
    ) {
        return ResponseEntity.ok(
                payrollService.getHistory(empId)
        );
    }

    // 3.payslip generator
    @GetMapping("/{id}/payslip")
    public ResponseEntity<byte[]>  downloadPayslip(
            @PathVariable("id") Long id
    )
    {
        byte[] pdf = payslipService.generatePayslip(id);
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=payslip.pdf")
                .contentType(MediaType.APPLICATION_PDF)
                .body(pdf);
    }



}
