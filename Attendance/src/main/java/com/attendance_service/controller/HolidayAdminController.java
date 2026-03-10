package com.attendance_service.controller;

import com.attendance_service.model.Holiday;
import com.attendance_service.service.HolidayService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/holiday/admin")
@PreAuthorize("hasRole('ADMIN')")
public class HolidayAdminController {

    @Autowired
    private HolidayService service;

    // add holiday
    @PostMapping("/add")
    public Holiday add(@RequestBody Holiday holiday) {
        return service.addHoliday(holiday);
    }


}
