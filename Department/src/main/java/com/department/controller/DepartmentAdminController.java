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
@RequestMapping("/department/admin")
@PreAuthorize("hasRole('ADMIN')")
public class DepartmentAdminController {


    @Autowired
    private DepartmentService departmentService;

    @Autowired
    private EmployeeFeignClient employeeClient;


    // 1. create department
    @PostMapping("/create")
    public ResponseEntity<?> create( @Valid @RequestBody Department dept)
    {
        Department department = departmentService.createDepartment(dept);
        return ResponseEntity.ok().body("successfully created a department with id " + department.getDepartmentId()) ;
    }

    // 2. update department
    @PutMapping("/{deptId}")
    public ResponseEntity<String> update(@Valid @PathVariable("deptId") String departmentId, @RequestBody Department updated)
    {
        Department department =  departmentService.update(departmentId,updated);
        return ResponseEntity.ok().body("Updated department Successfully");
    }

    // 3. delete department
    @DeleteMapping("/{deptId}")
    public ResponseEntity<String> delete(
            @PathVariable("deptId") String departmentId) {

        departmentService.remove(departmentId);
        return ResponseEntity.ok("Department deleted successfully");
    }


}
