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
@RequestMapping("/payroll/admin")
@PreAuthorize("hasAnyRole('ADMIN')")
public class PayrollAdminController {

    @Autowired
    private PayrollService payrollService;

    @Autowired
    private PayslipService payslipService;

    // 1.approve payroll
    @PostMapping("/{payroll_id}")
    public void approvePayroll(@PathVariable("payroll_id") Long id)
    {
        this.payrollService.approvePayroll(id);
    }

}
