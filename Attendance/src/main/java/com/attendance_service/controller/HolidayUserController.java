package com.attendance_service.controller;

import com.attendance_service.dao.HolidayRepository;
import com.attendance_service.model.Holiday;
import com.attendance_service.service.HolidayService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/holiday/user")
@PreAuthorize("hasAnyRole('ADMIN','USER')")
public class HolidayUserController {

    @Autowired
    private HolidayService service;

   //get list of holidays
    @GetMapping("/all")
    public List<Holiday> all() {
        return service.getAllHolidays();
    }
}
