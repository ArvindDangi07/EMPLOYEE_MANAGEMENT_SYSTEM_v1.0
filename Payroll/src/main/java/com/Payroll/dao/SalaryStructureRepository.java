package com.Payroll.dao;

import com.Payroll.model.SalaryStructure;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SalaryStructureRepository
        extends JpaRepository<SalaryStructure, Long> {

    // Get all salary components for employee
    List<SalaryStructure> findByEmployeeId(String employeeId);

    void deleteByEmployeeId(String employeeId);
}