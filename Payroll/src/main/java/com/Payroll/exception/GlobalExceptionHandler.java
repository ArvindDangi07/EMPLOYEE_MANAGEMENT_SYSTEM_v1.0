package com.Payroll.exception;

import com.Payroll.response.ErrorResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(PayrollException.class)
    public ResponseEntity<String> handlePayrollException(PayrollException e)
    {
        ErrorResponse errorResponse = new ErrorResponse
                (
                        e.getMessage(),
                        LocalDateTime.now(),
                        "payroll Already Generated!!"

                );
        return new ResponseEntity<>(errorResponse.toString(), HttpStatus.INTERNAL_SERVER_ERROR);


    }

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<String> handleResourceNotFoundException(ResourceNotFoundException e)
    {
        ErrorResponse errorResponse = new ErrorResponse
                (
                        e.getMessage(),
                        LocalDateTime.now(),
                        "Employee Not Found in our Database!!"
                );

        return new ResponseEntity<>(errorResponse.toString(), HttpStatus.NOT_FOUND);
    }


    @ExceptionHandler(IllegalStateException.class)
    public ResponseEntity<String> handleIllegalStateException(IllegalStateException e)
    {
        ErrorResponse errorResponse = new ErrorResponse
                (
                        e.getMessage(),
                        LocalDateTime.now(),
                        "Payroll Already Generated!!"
                );
        return new ResponseEntity<>(errorResponse.toString(), HttpStatus.INTERNAL_SERVER_ERROR);

    }
}
