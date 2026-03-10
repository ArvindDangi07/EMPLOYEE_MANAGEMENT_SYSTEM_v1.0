package com.attendance_service.service;

import com.attendance_service.dao.AttendanceRepository;
import com.attendance_service.dao.HolidayRepository;
import com.attendance_service.model.Attendance;
import com.attendance_service.model.Holiday;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.List;

@Service
public class HolidayService {

    @Autowired
    private HolidayRepository repo;

    @Autowired
    private AttendanceRepository attendanceRepository;



      //1. Add new public holiday
     // Weekends should NOT be stored in DB

    public Holiday addHoliday(Holiday holiday) {

        if (holiday.getHolidayDate() == null) {
            throw new RuntimeException("Holiday date cannot be null");
        }

        if (repo.existsByHolidayDate(holiday.getHolidayDate())) {
            throw new RuntimeException("Holiday already exists");
        }

        Holiday saved = repo.save(holiday);

        List<Attendance> attendances =
                attendanceRepository.findByAttendanceDate(
                        saved.getHolidayDate()
                );

        for (Attendance attendance : attendances) {
            attendance.setStatus("HOLIDAY");
        }

        attendanceRepository.saveAll(attendances);

        return saved;
    }



      // 2.Get all public holidays

    public List<Holiday> getAllHolidays() {
        return repo.findAll();
    }


     // Check if given date is weekend

    public boolean isWeekend(LocalDate date) {
        DayOfWeek day = date.getDayOfWeek();
        return day == DayOfWeek.SATURDAY || day == DayOfWeek.SUNDAY;
    }


     // Check if date is holiday (weekend OR public holiday)

    public boolean isHoliday(LocalDate date) {

        // Weekend auto-detect
        if (isWeekend(date)) {
            return true;
        }

        // Check DB public holiday
        return repo.existsByHolidayDate(date);
    }
}
