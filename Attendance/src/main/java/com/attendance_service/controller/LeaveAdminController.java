package com.attendance_service.controller;


import com.attendance_service.model.Leave;
import com.attendance_service.model.LeaveRequestDTO;
import com.attendance_service.service.LeaveService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.Map;


@RestController
@RequestMapping("/leave/admin")
@PreAuthorize("hasRole('ADMIN')")
public class LeaveAdminController {

    @Autowired
    private LeaveService leaveService;

    // approve leave
    @PostMapping("/approve/{id}")
    public ResponseEntity<Leave> approve(@PathVariable Long id) {
        return ResponseEntity.ok(leaveService.approveLeave(id));
    }


}

