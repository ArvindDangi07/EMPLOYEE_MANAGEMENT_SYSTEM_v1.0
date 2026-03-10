package com.department.controller;

import com.department.model.Department;
import com.department.service.DepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/department")
@PreAuthorize("hasAnyRole('ADMIN','USER')")
public class OrganizationController {

    @Autowired
    private DepartmentService departmentService;

    // 1.get all the department by organization I'd
    @GetMapping("/all/{orgId}")
    public ResponseEntity<List<Department>> getAllDepartmentByOrganizationId(@PathVariable("orgId") String organizationId)
    {
        List<Department> department = departmentService.getByDepartmentsByOrganizationId(organizationId);
        return ResponseEntity.ok(department);
    }
}
