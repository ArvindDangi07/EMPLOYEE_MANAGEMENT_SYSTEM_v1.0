package com.Organization.service;

import com.Organization.dao.OrganizationRepo;
import com.Organization.model.Organization;

import com.Organization.response.OrganizationNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrganizationService {

    @Autowired
    private OrganizationRepo organizationRepo;


    // 1.create organization Handler
    public Organization newOrganization(Organization organization)
    {

        return organizationRepo.save(organization);
    }

    // 2.get organization by id handler
    public Organization getOrganizationById(String organizationId)
    {
        return organizationRepo.findByOrganizationId(organizationId)
                .orElseThrow(() -> new RuntimeException("Organization not found by this ID"));
    }


    // 3.get all organization Handler
    public  List<Organization> getAllOrganizations()
    {
        return organizationRepo.findAll();
    }

    // 4.updated organization
    public Organization updateOrganizationById(String organizationId,Organization update)
    {
        Organization organization = organizationRepo.findByOrganizationId(organizationId)
                .orElseThrow(() -> new OrganizationNotFoundException("Organization not Found for update"));


        organization.setOrganizationName(update.getOrganizationName());
        organization.setOrganizationAddress(update.getOrganizationAddress());
        organization.setOrganizationCode(update.getOrganizationCode());
        organization.setOrganizationHead(update.getOrganizationHead());
        organization.setHrEmail(update.getHrEmail());
        organization.setSupportEmail(update.getSupportEmail());
        organization.setStatus(update.getStatus());
        return organizationRepo.save(organization);
    }

    // 5.remove organization handler
    public void removeOrganizationById(String organizationId)
    {
        Organization organization = organizationRepo.findByOrganizationId(organizationId)
                .orElseThrow(() -> new OrganizationNotFoundException("Organization not found for remove"));

        organizationRepo.delete(organization);
    }
}
