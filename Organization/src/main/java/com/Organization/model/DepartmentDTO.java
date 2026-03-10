package com.Organization.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DepartmentDTO
{

    private String departmentId;
    private String departmentName;
    private String departmentHead;
    private String organizationId;

}
