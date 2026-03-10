package com.attendance_service.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class LeaveType {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Example: SICK, CASUAL, LOP
    @Column(unique = true)
    private String name;

    // true = Paid leave, false = Unpaid leave
    private boolean paid;

    // Maximum allowed per year (null = unlimited like LOP)
    private Integer annualLimit;
}
