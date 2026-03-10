package com.attendance_service.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LeaveRequestDTO
{
    private String employeeId;
    private String leaveType;  // SICK, LOP etc
    private LocalDate startDate;
    private LocalDate endDate;
}
