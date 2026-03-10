package com.department.response;

import org.springframework.web.bind.annotation.RestControllerAdvice;

public class DepartmentNotFoundException extends RuntimeException {
    public DepartmentNotFoundException(String message)
    {
        super(message);
    }
}
