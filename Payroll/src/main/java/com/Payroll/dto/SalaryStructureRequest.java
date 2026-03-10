package com.Payroll.dto;

import lombok.Data;

import java.util.List;

@Data
public class SalaryStructureRequest {

    private String employeeId;
    private List<SalaryComponentDTO> components;
}
