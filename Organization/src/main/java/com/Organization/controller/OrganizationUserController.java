package com.Organization.controller;


import com.Organization.model.Organization;
import com.Organization.service.OrganizationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/organization/user")
@PreAuthorize("hasAnyRole('ADMIN','USER')")
public class OrganizationUserController {

    @Autowired
    private OrganizationService organizationService;


    // 1.get single organization
    @GetMapping("/get/{id}")
    public ResponseEntity<Organization> getOrganization(@PathVariable("id") String organizationId) {
        Organization organization = organizationService.getOrganizationById(organizationId);
        return ResponseEntity.ok(organization);
    }

    //  2.get all organizations
    @GetMapping("/all")
    public ResponseEntity<List<Organization>> getAllOrganizations() {
        return ResponseEntity.ok(organizationService.getAllOrganizations());
    }

}
