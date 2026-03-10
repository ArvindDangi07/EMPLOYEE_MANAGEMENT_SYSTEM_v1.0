package com.Organization.exceptionHandler;

import com.Organization.response.ErrorResponse;
import com.Organization.response.OrganizationNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(OrganizationNotFoundException.class)
    public ResponseEntity<?> handleOrganizationNotFoundException(OrganizationNotFoundException e) {
        ErrorResponse errorResponse = new ErrorResponse(
                e.getMessage(),
                "Organization Not Existed!!",
                LocalDateTime.now()

        );
        return new ResponseEntity<>(errorResponse, HttpStatus.NOT_FOUND);
    }
}
