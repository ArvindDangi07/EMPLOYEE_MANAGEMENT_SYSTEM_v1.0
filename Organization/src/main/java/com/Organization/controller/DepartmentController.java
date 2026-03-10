package com.Organization.controller;


import com.Organization.feign.DepartmentFeignClient;
import com.Organization.model.DepartmentDTO;
import com.Organization.model.Organization;
import com.Organization.service.OrganizationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/organization/user")
@PreAuthorize("hasAnyRole('ADMIN','USER')")
public class DepartmentController {

    @Autowired
    private OrganizationService organizationService;

    @Autowired
    private DepartmentFeignClient departmentFeignClient;

    // 1.get particular Department
    @GetMapping("{orgId}/department/{deptId}")
    public Map<String,Object> getDepartmentById
    (
            @PathVariable("orgId")  String organizationId,
            @PathVariable("deptId") String departmentId)
    {
        Organization organization = organizationService.getOrganizationById(organizationId);
        DepartmentDTO departmentDTO = departmentFeignClient.findById(departmentId);

        Map<String,Object> response = new HashMap<>();
        response.put("department",departmentDTO);
        response.put("organization",organization);
        return response;
    }

    //  2.get all Department by Organization I'd
    @GetMapping("/departments/{orgId}")
    public ResponseEntity<List<DepartmentDTO>> getAllDepartments(@PathVariable("orgId") String organizationId)
    {
        List<DepartmentDTO> departmentDTO = departmentFeignClient.findAll(organizationId);
        return ResponseEntity.ok(departmentDTO);

    }



}
