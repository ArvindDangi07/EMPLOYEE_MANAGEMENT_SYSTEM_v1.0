package com.Payroll.dao;


import com.Payroll.model.EmployeePayroll;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface EmployeePayrollRepository
        extends JpaRepository<EmployeePayroll, Long> {

    // Prevent duplicate payroll generation
    Optional<EmployeePayroll>
    findByEmployeeIdAndMonthAndYear(
            String employeeId,
            int month,
            int year
    );

    // Fetch payroll history of employee
    List<EmployeePayroll> findByEmployeeId(String employeeId);

}
