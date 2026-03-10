package com.Payroll.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class EmployeeDTO {

    private Long id;

    @JsonProperty("employeeId")
    private String employeeCode;

    @JsonProperty("employeeName")
    private String name;

    @JsonProperty("employeeEmail")
    private String email;

    @JsonProperty("departmentId")
    private String department;

    @JsonProperty("employeeDesignation")
    private String designation;
}