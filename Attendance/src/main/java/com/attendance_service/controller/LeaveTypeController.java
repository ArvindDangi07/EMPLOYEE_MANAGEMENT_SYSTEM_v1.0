package com.attendance_service.controller;

import com.attendance_service.dao.LeaveTypeRepository;
import com.attendance_service.model.LeaveType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/leave-type")
@PreAuthorize("hasAnyRole('ADMIN','USER')")
public class LeaveTypeController {

    @Autowired
    private LeaveTypeRepository repository;

    @PostMapping("/add")
    public LeaveType add(@RequestBody LeaveType type) {
        return repository.save(type);
    }
}

