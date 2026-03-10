package com.Employee.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;   // REAL PRIMARY KEY

    @Column(unique = true)
    private String employeeId; // BUSINESS ID (EMP1234)


    @NotBlank(message="*Name field must be required")
    @Size(max = 50 , message = "Name must not exceed 50 characters")
    @Column(length = 50,name = "Name")
    private String employeeName;


    @NotBlank(message = "*Email is required")
    @Pattern(
            regexp = "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,6}$",
            message = "Invalid email format"
    )
    @Column(unique = true,name="Email")
    private String employeeEmail;

    @NotBlank(message = "*Phone number is required")
    @Pattern(
            regexp = "^(\\+91|0)?[6-9]\\d{9}$",
            message = "Invalid Indian phone number"
    )
    @Column(name = "Phone", unique = true)
    private String employeePhone;

    @Column(name="Salary")
    private String employeeSalary;


    @Column(name = "department_id")
    private String departmentId;


    @Column(name="Role")
    private String employeeRole;


    @Column(name = "Designation")
    private String employeeDesignation;

    @Column(name = "Status")
    private String employeeStatus;


    @Column(length = 200,name="Address")
    private String employeeAddress;


}
