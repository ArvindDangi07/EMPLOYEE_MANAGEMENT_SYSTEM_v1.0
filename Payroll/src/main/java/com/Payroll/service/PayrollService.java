package com.Payroll.service;

import com.Payroll.dao.EmployeePayrollRepository;
import com.Payroll.dao.SalaryStructureRepository;
import com.Payroll.exception.PayrollException;
import com.Payroll.exception.ResourceNotFoundException;
import com.Payroll.feign.AttendanceFeignClient;
import com.Payroll.feign.EmployeeFeignClient;
import com.Payroll.model.EmployeePayroll;
import com.Payroll.model.PayrollStatus;
import com.Payroll.model.SalaryStructure;
import feign.FeignException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class PayrollService {

    @Autowired
    private SalaryStructureRepository salaryStructureRepository;

    @Autowired
    private EmployeePayrollRepository employeePayrollRepository;

    @Autowired
    private AttendanceFeignClient attendanceFeignClient;

    @Autowired
    private EmployeeFeignClient employeeFeignClient;



     // Generate / Regenerate payroll

    @Transactional
    public EmployeePayroll generatePayroll(String employeeId, int month, int year) {

        // 1️. Validate Employee Exists
        try {
            employeeFeignClient.validateEmployee(employeeId);
        } catch (FeignException.NotFound ex) {
            throw new ResourceNotFoundException(
                    "Employee not found with id: " + employeeId
            );
        }

        // 2️. Check existing payroll → delete (REGENERATE LOGIC)
        Optional<EmployeePayroll> existing =
                employeePayrollRepository
                        .findByEmployeeIdAndMonthAndYear(employeeId, month, year);

        existing.ifPresent(employeePayrollRepository::delete);

        // 3️. Get Attendance Summary
        Map<String, Integer> summary =
                attendanceFeignClient.getMonthlySummary(employeeId, month, year);

        int totalDays = summary.getOrDefault("totalDays", 0);
        int presentDays = summary.getOrDefault("presentDays", 0);
        int paidLeaveDays = summary.getOrDefault("paidLeaveDays", 0);
        int unpaidLeaveDays = summary.getOrDefault("unpaidLeaveDays", 0);
        int holidayDays = summary.getOrDefault("holidayDays", 0);

        if (totalDays == 0) {
            throw new PayrollException("Attendance data not found for given month/year");
        }

        // 4️. Get Salary Structure
        List<SalaryStructure> structures =
                salaryStructureRepository.findByEmployeeId(employeeId);

        if (structures.isEmpty()) {
            throw new PayrollException(
                    "Salary structure not found for employee: " + employeeId
            );
        }

        double totalEarnings = 0.0;
        double totalDeductions = 0.0;

        // 5️. Calculate FIXED components
        for (SalaryStructure structure : structures) {

            if (structure.getAmount() != null) {

                if ("EARNING".equalsIgnoreCase(structure.getType())) {
                    totalEarnings += structure.getAmount();
                } else if ("DEDUCTION".equalsIgnoreCase(structure.getType())) {
                    totalDeductions += structure.getAmount();
                }
            }
        }

        // 6️. Calculate PERCENTAGE components
        for (SalaryStructure structure : structures) {

            if (structure.getPercentage() != null) {

                double calculatedValue =
                        (structure.getPercentage() / 100.0) * totalEarnings;

                if ("EARNING".equalsIgnoreCase(structure.getType())) {
                    totalEarnings += calculatedValue;
                } else if ("DEDUCTION".equalsIgnoreCase(structure.getType())) {
                    totalDeductions += calculatedValue;
                }
            }
        }

        // 7️. Gross Salary
        double grossSalary = totalEarnings - totalDeductions;

        // 8️. Per Day Salary (Holiday not deducted)
        int payableBaseDays = totalDays - holidayDays;

        if (payableBaseDays <= 0) {
            throw new PayrollException("Invalid payable days calculation");
        }

        double perDaySalary = grossSalary / payableBaseDays;

        // 9️. Payable Days
        int payableDays = presentDays + paidLeaveDays + holidayDays;

        double netSalary = perDaySalary * payableDays;

        // 10. Create Payroll
        EmployeePayroll payroll = new EmployeePayroll();

        payroll.setEmployeeId(employeeId);
        payroll.setMonth(month);
        payroll.setYear(year);
        payroll.setGrossSalary(grossSalary);
        payroll.setNetSalary(netSalary);
        payroll.setPresentDays(presentDays);
        payroll.setPaidLeaveDays(paidLeaveDays);
        payroll.setUnpaidLeaveDays(unpaidLeaveDays);
        payroll.setHolidayDays(holidayDays);
        payroll.setStatus(PayrollStatus.GENERATED);
        payroll.setCreatedDate(LocalDateTime.now());

        return employeePayrollRepository.save(payroll);
    }



     // View payroll history

    public List<EmployeePayroll> getHistory(String empId) {

        try {
            employeeFeignClient.validateEmployee(empId);
        } catch (FeignException.NotFound ex) {
            throw new ResourceNotFoundException(
                    "Employee not found with id: " + empId
            );
        }

        return employeePayrollRepository.findByEmployeeId(empId);
    }


    // approve payroll service
    @Transactional
    public void approvePayroll(Long id)
    {
        EmployeePayroll payroll = employeePayrollRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(" Payroll not found with id: " ));
        if(payroll.getStatus()!=(PayrollStatus.GENERATED))
        {
            throw new IllegalStateException("Only GENERATED payroll can be approved");
        }

        payroll.setStatus(PayrollStatus.APPROVED);
        payroll.setApprovedDate(LocalDateTime.now());

        employeePayrollRepository.save(payroll);
    }
}
