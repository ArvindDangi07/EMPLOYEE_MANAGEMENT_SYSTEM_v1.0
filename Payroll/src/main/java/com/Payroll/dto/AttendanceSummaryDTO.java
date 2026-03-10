package com.Payroll.dto;


import lombok.Data;

@Data
public class AttendanceSummaryDTO {

    private int  totalDays;
    private int  presentDays;
    private int  paidLeaveDays;
    private int  unpaidLeaveDays;
    private int  holidayDays;
    private int  absentDays;
}
