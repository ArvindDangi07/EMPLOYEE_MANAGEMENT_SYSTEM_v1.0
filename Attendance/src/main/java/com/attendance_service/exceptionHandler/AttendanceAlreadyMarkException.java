package com.attendance_service.exceptionHandler;

public class AttendanceAlreadyMarkException extends RuntimeException{
    public AttendanceAlreadyMarkException(String message){
        super(message);
    }

}
