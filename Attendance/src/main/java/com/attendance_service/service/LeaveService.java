package com.attendance_service.service;

import com.attendance_service.dao.*;
import com.attendance_service.exceptionHandler.ResourceNotFoundException;
import com.attendance_service.feign.EmployeeFeignClient;
import com.attendance_service.model.*;
import feign.FeignException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.*;

@Service
public class LeaveService {

    @Autowired
    private LeaveRepository leaveRepository;

    @Autowired
    private LeaveTypeRepository leaveTypeRepository;

    @Autowired
    private EmployeeFeignClient employeeFeignClient;

    @Autowired
    private AttendanceService attendanceService;


    /**
     * Apply for leave
     */
    public Leave applyLeave(
            String employeeId,
            String leaveTypeName,
            LocalDate startDate,
            LocalDate endDate
    ) {

        // 1️⃣ Employee Validation
        try {
            employeeFeignClient.getEmployee(employeeId);
        } catch (FeignException.NotFound ex) {
            throw new ResourceNotFoundException(
                    "Employee not found with id : " + employeeId
            );
        }

        // 2️⃣ Fetch LeaveType from DB using ID
        LeaveType dbLeaveType = leaveTypeRepository
                .findByName(leaveTypeName)
                .orElseThrow(() -> new RuntimeException("Leave type not found"));


        long days = ChronoUnit.DAYS.between(startDate, endDate) + 1;

        // 3️⃣ Validate Annual Limit (Only For Paid Leaves)
        if (dbLeaveType.isPaid() && dbLeaveType.getAnnualLimit() != null) {

            int currentYear = startDate.getYear();

            LocalDate yearStart = LocalDate.of(currentYear, 1, 1);
            LocalDate yearEnd = LocalDate.of(currentYear, 12, 31);

            List<Leave> approvedLeaves =
                    leaveRepository
                            .findByEmployeeIdAndStatusAndStartDateBetween(
                                    employeeId,
                                    "APPROVED",
                                    yearStart,
                                    yearEnd
                            );

            long usedDays = approvedLeaves.stream()
                    .filter(l ->
                            l.getLeaveType() != null &&
                                    l.getLeaveType().getId().equals(l.getLeaveType().getId())
                    )

                    .mapToLong(l ->
                            ChronoUnit.DAYS.between(
                                    l.getStartDate(),
                                    l.getEndDate()) + 1)
                    .sum();

            if (usedDays + days > dbLeaveType.getAnnualLimit()) {
                throw new RuntimeException("Leave limit exceeded");
            }
        }

        // 4️⃣ Create Leave Object
        Leave leave = new Leave(
                null,
                employeeId,
                startDate,
                endDate,
                "PENDING",
                dbLeaveType
        );

        return leaveRepository.save(leave);
    }

    /**
     * Approve leave
     */
    public Leave approveLeave(Long leaveId) {

        Leave leave = leaveRepository.findById(leaveId)
                .orElseThrow(() ->
                        new RuntimeException("Leave not found"));

        leave.setStatus("APPROVED");

        Leave saved = leaveRepository.save(leave);

        attendanceService.initializeMonth(
                leave.getEmployeeId(),
                leave.getStartDate().getMonthValue(),
                leave.getStartDate().getYear()
        );

        attendanceService.applyLeaveToAttendance(saved);

        return saved;
    }


    /**
     * Monthly leave summary
     */
    public Map<String, Integer> getMonthlyLeaveSummary(
            String employeeId,
            int month,
            int year
    ) {

        // 1️⃣ Employee validation
        try {
            employeeFeignClient.getEmployee(employeeId);
        } catch (FeignException.NotFound ex) {
            throw new ResourceNotFoundException(
                    "Employee not found with id : " + employeeId
            );
        }

        LocalDate monthStart = LocalDate.of(year, month, 1);
        LocalDate monthEnd = monthStart.withDayOfMonth(monthStart.lengthOfMonth());

        List<Leave> approvedLeaves =
                leaveRepository.findByEmployeeIdAndStatus(employeeId, "APPROVED");

        int paidLeaveDays = 0;
        int unpaidLeaveDays = 0;

        for (Leave leave : approvedLeaves) {

            // Check overlap
            if (!leave.getEndDate().isBefore(monthStart) &&
                    !leave.getStartDate().isAfter(monthEnd)) {

                // 🔥 Trim leave inside month boundary
                LocalDate actualStart =
                        leave.getStartDate().isBefore(monthStart)
                                ? monthStart
                                : leave.getStartDate();

                LocalDate actualEnd =
                        leave.getEndDate().isAfter(monthEnd)
                                ? monthEnd
                                : leave.getEndDate();

                long days =
                        ChronoUnit.DAYS.between(actualStart, actualEnd) + 1;

                if (leave.getLeaveType().isPaid())
                    paidLeaveDays += days;
                else
                    unpaidLeaveDays += days;
            }
        }

        Map<String, Integer> result = new HashMap<>();
        result.put("paidLeaveDays", paidLeaveDays);
        result.put("unpaidLeaveDays", unpaidLeaveDays);

        return result;
    }

}
