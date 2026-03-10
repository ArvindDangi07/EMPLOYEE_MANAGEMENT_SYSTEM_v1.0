package com.attendance_service.feign;

import com.attendance_service.config.FeignConfig;
import com.attendance_service.model.EmployeeDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "employee-service",
        configuration = FeignConfig.class
      //  url = "http://localhost:8081"
        )
public interface EmployeeFeignClient {

    @GetMapping("/employee/user/get/{id}")
    EmployeeDTO getEmployee(@PathVariable("id") String employeeId);
}
