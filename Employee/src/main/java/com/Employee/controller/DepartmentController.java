package com.Employee.controller;

import com.Employee.model.Employee;
import com.Employee.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/employees")
@PreAuthorize("hasAnyRole('ADMIN','USER')")
public class DepartmentController {

    @Autowired
    private EmployeeService employeeService;


    // department get all employees
    @GetMapping("department/{deptId}")
    public ResponseEntity<List<Employee>> getEmployeesByDepartment(
            @PathVariable("deptId") String departmentId) {

        return ResponseEntity.ok(
                employeeService.getEmployeesByDepartmentId(departmentId)
        );
    }
}
