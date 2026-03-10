package com.Payroll.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
//@Table(
//        uniqueConstraints = @UniqueConstraint(columnNames = {"employeeId","month","year"})
//)

public class EmployeePayroll {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String employeeId;
    private int month;
    private int year;

    private double grossSalary;
    private double netSalary;

    private int presentDays;
    private int paidLeaveDays;
    private int unpaidLeaveDays;
    private int holidayDays;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private PayrollStatus status;

    @CreationTimestamp
    private LocalDateTime createdDate;

    private LocalDateTime approvedDate;
    private LocalDateTime paidDate;


}
