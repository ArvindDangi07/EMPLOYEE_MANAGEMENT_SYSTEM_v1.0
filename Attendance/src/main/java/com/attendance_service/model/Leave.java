package com.attendance_service.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "employee_leave")
public class Leave {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String employeeId;

    private LocalDate startDate;
    private LocalDate endDate;

    // PENDING / APPROVED / REJECTED
    private String status;


    /* Link to LeaveType (Is case me:
    Bahut saari Leave requests
    Ek hi LeaveType se related ho sakti hain );

     */

    @ManyToOne(optional = false)
    @JoinColumn(name = "leave_type_id", nullable = false)
    private LeaveType leaveType;
}
