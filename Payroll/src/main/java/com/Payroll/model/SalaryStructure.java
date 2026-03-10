package com.Payroll.model;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class SalaryStructure {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String employeeId;


    //  BASIC / HRA / BONUS / PF etc;
    private String componentName;

    // EARNING / DEDUCTION
    private String type;

    private Double amount;  // Fixed amount
    private Double percentage;   // optional percentage











}
