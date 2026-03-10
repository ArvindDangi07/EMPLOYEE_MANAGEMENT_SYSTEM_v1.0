package com.Organization.dao;

import com.Organization.model.Organization;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface OrganizationRepo extends JpaRepository<Organization,Long>
{
  Optional< Organization > findByOrganizationId(String organizationId);

}
