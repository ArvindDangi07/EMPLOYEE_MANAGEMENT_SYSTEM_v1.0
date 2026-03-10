package com.attendance_service.controller;

import com.attendance_service.model.Attendance;
import com.attendance_service.service.AttendanceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/attendance/admin")
@PreAuthorize("hasRole('ADMIN')")
public class AttendanceAdminController
{

    @Autowired
    private AttendanceService attendanceService;


    // 1.mark the attendance
    @PostMapping("/mark")
    public ResponseEntity<Attendance> markAttendance(
            @RequestBody Attendance attendance
    ) {
        Attendance saved = attendanceService.markAttendance(
                attendance.getEmployeeId(),
                attendance.getAttendanceDate()
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

}
