package com.attendance_service.exceptionHandler;

public class LeaveNotFoundException extends RuntimeException{
   public LeaveNotFoundException(String message){
       super(message);
   }
}
