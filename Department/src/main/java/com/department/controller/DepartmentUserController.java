package com.department.controller;

import com.department.feign.EmployeeFeignClient;
import com.department.model.Department;
import com.department.service.DepartmentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/department/user")
@PreAuthorize("hasAnyRole('ADMIN','USER')")
public class DepartmentUserController {


    @Autowired
    private DepartmentService departmentService;

    @Autowired
    private EmployeeFeignClient employeeClient;


    // 1 .get all department
    @GetMapping("/all")
    public ResponseEntity<List<Department>> getAll()
    {
        return ResponseEntity.ok().body(departmentService.getAll());
    }

    // 2. get particular department
    @GetMapping("/{deptId}")
    public ResponseEntity<Department> getOne(@PathVariable("deptId") String departmentId)
    {
        return ResponseEntity.ok(departmentService.getByDepartmentId(departmentId));
    }

}
