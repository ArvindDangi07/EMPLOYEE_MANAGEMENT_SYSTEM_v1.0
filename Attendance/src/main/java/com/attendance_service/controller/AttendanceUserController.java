package com.attendance_service.controller;

import com.attendance_service.model.Attendance;
import com.attendance_service.service.AttendanceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/attendance/user")
@PreAuthorize("hasAnyRole('ADMIN','USER')")
public class AttendanceUserController
{

    @Autowired
    private AttendanceService attendanceService;

    // employee can see all the attendance of self
//    @GetMapping("/employee/{empId}")
//    public ResponseEntity<List<Attendance>> getAll(@PathVariable("empId") String employeeId)
//    {
//      List<Attendance> attendance = attendanceService.getEmployeeAttendance(employeeId);
//        return ResponseEntity.status(HttpStatus.OK).body(attendance);
//
//    }


    @GetMapping("/summary/{empId}/{month}/{year}")
    public ResponseEntity<Map<String, Integer> > summary(
            @PathVariable String empId,
            @PathVariable int month,
            @PathVariable int year
    )
    {
        return ResponseEntity.status(HttpStatus.OK).body(attendanceService
                .getMonthlySummary(empId, month, year));
    }



}
