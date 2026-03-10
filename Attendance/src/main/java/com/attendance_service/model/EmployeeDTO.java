package com.attendance_service.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EmployeeDTO {

    private String employeeId;      // EMP1234
    private String employeeName;    // Rahul Sharma
    private String departmentId;    // DEPT709
    private String employeeRole;    // DEVELOPER / HR
    private String employeeStatus;  // ACTIVE / INACTIVE
}
