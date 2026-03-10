package com.department.controller;

import com.department.feign.EmployeeFeignClient;
import com.department.model.Department;
import com.department.model.EmployeeDTO;
import com.department.service.DepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/department/user")
@PreAuthorize("hasAnyRole('ADMIN','USER')")
public class EmployeeController {

    @Autowired
    private DepartmentService departmentService;

    @Autowired
    private EmployeeFeignClient employeeClient;



    // 1. to get all employees of particular department
    @GetMapping("/{deptId}/employees")
    public List<EmployeeDTO> getEmployees(@PathVariable("deptId") String departmentId)
    {
        return employeeClient.getEmployeesByDepartment(departmentId);
    }

    // 2. get profile of employee
    @GetMapping("/{departmentId}/employee/{employeeId}")
    public Map<String, Object> getOneEmployeeProfile(
            @PathVariable String departmentId,
            @PathVariable String employeeId
    ) {

        Department department = departmentService.getByDepartmentId(departmentId);
        EmployeeDTO employee = employeeClient.getEmployeeById(employeeId);

        Map<String, Object> response = new HashMap<>();
        response.put("department", department);
        response.put("employee", employee);

        return response;
    }


}
