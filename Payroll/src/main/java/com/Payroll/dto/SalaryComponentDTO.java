package com.Payroll.dto;
import lombok.Data;

@Data
public class SalaryComponentDTO {

    private String componentName;   // BASIC, HRA, PF etc
    private String type;            // EARNING / DEDUCTION
    private Double amount;
    private Double percentage;
}
