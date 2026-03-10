package com.attendance_service.dao;

import com.attendance_service.model.Leave;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface LeaveRepository extends JpaRepository<Leave, Long> {

    List<Leave> findByEmployeeIdAndStatus(String employeeId, String status);

    List<Leave> findByEmployeeIdAndStatusAndStartDateBetween(
            String employeeId,
            String status,
            LocalDate start,
            LocalDate end
    );
}
