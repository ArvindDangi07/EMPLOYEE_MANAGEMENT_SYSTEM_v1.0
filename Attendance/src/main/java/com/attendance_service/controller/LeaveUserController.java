package com.attendance_service.controller;


import com.attendance_service.model.Leave;
import com.attendance_service.model.LeaveRequestDTO;
import com.attendance_service.service.LeaveService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.Map;


@RestController
@RequestMapping("/leave/user")
@PreAuthorize("hasAnyRole('ADMIN','USER')")
public class LeaveUserController {

    @Autowired
    private LeaveService leaveService;

    // 1.apply leave
    @PostMapping("/apply")
    public ResponseEntity<Leave> apply(@RequestBody LeaveRequestDTO request) {

        Leave saved = leaveService.applyLeave(
                request.getEmployeeId(),
                request.getLeaveType(),
                request.getStartDate(),
                request.getEndDate()
        );

        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }


    // 2.summary of attendance
    @GetMapping("/summary/{empId}/{month}/{year}")
    public ResponseEntity<Map<String, Integer>> summary(
            @PathVariable String empId,
            @PathVariable int month,
            @PathVariable int year
    ) {
        return ResponseEntity.ok(leaveService
                .getMonthlyLeaveSummary(empId, month, year));
    }
}

