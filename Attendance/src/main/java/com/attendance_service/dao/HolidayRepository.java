package com.attendance_service.dao;

import com.attendance_service.model.Holiday;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;

public interface HolidayRepository extends JpaRepository<Holiday,Long> {
    boolean existsByHolidayDate(LocalDate date);
}

