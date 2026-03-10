package com.department.feign;

import com.department.config.FeignConfig;
import com.department.model.EmployeeDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(
        name = "employee-service",
        configuration = FeignConfig.class
       // url = "http://localhost:8081"
)
public interface EmployeeFeignClient
{
    // 1.get all employees by same department
    @GetMapping("/employees/department/{deptId}")
    List<EmployeeDTO> getEmployeesByDepartment(@PathVariable("deptId") String departmentId);

    // 2.get single employee profile
    @GetMapping("employee/user/get/{id}")
    EmployeeDTO getEmployeeById(@PathVariable("id") String employeeId);

}
