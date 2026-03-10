package com.attendance_service.dao;

import com.attendance_service.model.Attendance;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface AttendanceRepository extends JpaRepository<Attendance, Long> {

    Optional<Attendance> findByEmployeeIdAndAttendanceDate(
            String employeeId,
            LocalDate attendanceDate
    );

    boolean existsByEmployeeIdAndAttendanceDate(
            String employeeId,
            LocalDate attendanceDate
    );

    List<Attendance> findByEmployeeIdAndAttendanceDateBetween(
            String employeeId,
            LocalDate start,
            LocalDate end
    );

    List<Attendance> findByAttendanceDate(LocalDate date);

    List<Attendance> findByEmployeeId(String employeeId);
}
