package com.attendance_service.service;

import com.attendance_service.dao.AttendanceRepository;
import com.attendance_service.dao.HolidayRepository;
import com.attendance_service.dao.LeaveRepository;
import com.attendance_service.exceptionHandler.ResourceNotFoundException;
import com.attendance_service.feign.EmployeeFeignClient;
import com.attendance_service.model.Attendance;
import com.attendance_service.model.Leave;
import feign.FeignException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.*;

@Service
public class AttendanceService {

    @Autowired
    private EmployeeFeignClient employeeFeignClient;

    @Autowired
    private AttendanceRepository attendanceRepository;

    @Autowired
    private LeaveRepository leaveRepository;

    @Autowired
    private HolidayService holidayService;


    /*
     * ENTERPRISE MODEL:
     * Initialize full month with ABSENT
     */
    public void initializeMonth(String employeeId, int month, int year) {

        LocalDate start = LocalDate.of(year, month, 1);
        LocalDate end = start.withDayOfMonth(start.lengthOfMonth());

        for (LocalDate date = start; !date.isAfter(end); date = date.plusDays(1)) {

            boolean exists = attendanceRepository
                    .existsByEmployeeIdAndAttendanceDate(employeeId, date);

            if (!exists) {

                String status = "ABSENT";

                if (holidayService.isHoliday(date)) {
                    status = "HOLIDAY";
                }

                Attendance attendance = new Attendance(
                        null,
                        employeeId,
                        date,
                        status,
                        null
                );

                attendanceRepository.save(attendance);
            }
        }
    }



    // 2.  Mark Present

    public Attendance markAttendance(String employeeId, LocalDate date) {

        try {
            employeeFeignClient.getEmployee(employeeId);
        } catch (FeignException.NotFound ex) {
            throw new ResourceNotFoundException(
                    "Employee not found with id : " + employeeId
            );
        }

        initializeMonth(employeeId, date.getMonthValue(), date.getYear());

        Attendance attendance = attendanceRepository
                .findByEmployeeIdAndAttendanceDate(employeeId, date)
                .orElseThrow(() ->
                        new RuntimeException("Attendance not initialized"));

        attendance.setStatus("PRESENT");

        return attendanceRepository.save(attendance);
    }


    /*
     * Update attendance after leave approval
     */
    public void applyLeaveToAttendance(Leave leave) {

        for (LocalDate date = leave.getStartDate();
             !date.isAfter(leave.getEndDate());
             date = date.plusDays(1)) {

            Attendance attendance = attendanceRepository
                    .findByEmployeeIdAndAttendanceDate(
                            leave.getEmployeeId(),
                            date
                    )
                    .orElse(null);

            if (attendance != null) {

                if (leave.getLeaveType().isPaid()) {
                    attendance.setStatus("PAID_LEAVE");
                } else {
                    attendance.setStatus("UNPAID_LEAVE");
                }

                attendanceRepository.save(attendance);
            }
        }
    }


    /*
     * Monthly Summary (PURE DB BASED)
     */
    public Map<String, Integer> getMonthlySummary(
            String employeeId,
            int month,
            int year
    ) {

        initializeMonth(employeeId, month, year);

        LocalDate start = LocalDate.of(year, month, 1);
        LocalDate end = start.withDayOfMonth(start.lengthOfMonth());

        List<Attendance> list =
                attendanceRepository
                        .findByEmployeeIdAndAttendanceDateBetween(
                                employeeId,
                                start,
                                end
                        );

        Map<String, Integer> result = new HashMap<>();

        int present = 0;
        int paid = 0;
        int unpaid = 0;
        int holiday = 0;
        int absent = 0;

        for (Attendance a : list) {

            switch (a.getStatus()) {

                case "PRESENT" -> present++;
                case "PAID_LEAVE" -> paid++;
                case "UNPAID_LEAVE" -> unpaid++;
                case "HOLIDAY" -> holiday++;
                default -> absent++;
            }
        }

        result.put("totalDays", list.size());
        result.put("presentDays", present);
        result.put("paidLeaveDays", paid);
        result.put("unpaidLeaveDays", unpaid);
        result.put("holidayDays", holiday);
        result.put("absentDays", absent);

        return result;
    }
}
