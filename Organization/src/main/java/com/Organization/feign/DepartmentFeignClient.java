package com.Organization.feign;

import com.Organization.config.FeignConfig;
import com.Organization.model.DepartmentDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient
        (
                name = "DEPARTMENT-SERVICE",
                configuration = FeignConfig.class
               // url = "http://localhost:8082"
        )
public interface DepartmentFeignClient
{

    // 1.get particular department
    @GetMapping("/department/{deptId}")
    DepartmentDTO findById(@PathVariable("deptId") String departmentId);

    // 2.get all Department
    @GetMapping("/department/all/{orgId}")
    List<DepartmentDTO> findAll(@PathVariable ("orgId") String organizationId);



}
