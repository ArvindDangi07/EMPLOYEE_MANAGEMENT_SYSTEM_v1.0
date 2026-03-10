package com.department.exceptionHandler;

import com.department.response.DepartmentNotFoundException;
import com.department.response.ErrorResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(DepartmentNotFoundException.class)
    public ResponseEntity<?> handleDepartmentNotFoundException(DepartmentNotFoundException e) {
        ErrorResponse errorResponse = new ErrorResponse(
                e.getMessage(),
                "Department Not Existed!!",
                LocalDateTime.now()

        );
        return new ResponseEntity<>(errorResponse, HttpStatus.NOT_FOUND);
    }
}

