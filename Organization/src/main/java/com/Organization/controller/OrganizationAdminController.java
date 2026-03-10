package com.Organization.controller;


import com.Organization.model.Organization;
import com.Organization.service.OrganizationService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/organization/admin")
@PreAuthorize("hasAnyRole('ADMIN')")
public class OrganizationAdminController {

    @Autowired
    private OrganizationService organizationService;


    // 1.create new organization
    @PostMapping("/new")
    public ResponseEntity<Organization> newOrganization(@Valid @RequestBody Organization organization) {
        Organization organization1 = organizationService.newOrganization(organization);
        return ResponseEntity.status(HttpStatus.CREATED).body(organization1);


    }


    // 2.update organization field
    @PutMapping("/{id}")
    public ResponseEntity<String> updateOrganization(@Valid @PathVariable("id") String organizationId, @RequestBody Organization update) {
        Organization organization1 = organizationService.updateOrganizationById(organizationId, update);
        return ResponseEntity.ok().body("Organization updated successfully");
    }

    // 3.Delete Organization
    @DeleteMapping("/remove/{id}")
    public ResponseEntity<String> removeOrganization(@PathVariable("id") String organizationId) {
        organizationService.removeOrganizationById(organizationId);
        return ResponseEntity.ok().body("Organization removed successfully");
    }


}
