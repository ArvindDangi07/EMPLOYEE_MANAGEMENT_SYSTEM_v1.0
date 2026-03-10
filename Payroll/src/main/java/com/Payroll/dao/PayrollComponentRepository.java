package com.Payroll.dao;

import com.Payroll.model.PayrollComponent;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PayrollComponentRepository
        extends JpaRepository<PayrollComponent, Long> {

    // Fetch breakdown of particular payroll
    List<PayrollComponent>
    findByEmployeePayrollId(Long employeePayrollId);
}