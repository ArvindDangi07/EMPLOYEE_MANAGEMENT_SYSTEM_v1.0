package com.Payroll.feign;

import com.Payroll.config.FeignConfig;
import com.Payroll.dto.AttendanceSummaryDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.Map;

@FeignClient(name = "ATTENDANCE-SERVICE",
            configuration = FeignConfig.class
        //url = "http://localhost:8084"
)
public interface AttendanceFeignClient {

    @GetMapping("/attendance/user/summary/{employeeId}/{month}/{year}")
    Map<String, Integer> getMonthlySummary(
            @PathVariable String employeeId,
            @PathVariable int month,
            @PathVariable int year
    );

}
