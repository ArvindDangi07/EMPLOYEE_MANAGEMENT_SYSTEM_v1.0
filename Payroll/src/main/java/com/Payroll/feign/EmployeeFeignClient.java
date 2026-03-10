package com.Payroll.feign;

import com.Payroll.config.FeignConfig;
import com.Payroll.dto.EmployeeDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "employee-service",
        configuration = FeignConfig.class
      //  url = "http://localhost:8081"
        )
public interface EmployeeFeignClient {

    @GetMapping("/employee/user/get/{id}")
    EmployeeDTO validateEmployee(@PathVariable("id") String employeeId);

    @GetMapping("/employees/{id}")
    EmployeeDTO getEmployeeById(@PathVariable("id") Long id);
}

