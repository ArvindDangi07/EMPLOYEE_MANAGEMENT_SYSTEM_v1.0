package com.Employee.controller;

import com.Employee.model.Confirmation;
import com.Employee.model.Employee;
import com.Employee.service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employee/admin")
@PreAuthorize("hasRole('ADMIN')")
public class EmployeeAdminController {

    @Autowired
    private EmployeeService employeeService;

    //1.add a employee
    @PostMapping("/create")
    public ResponseEntity<?> addEmployee(
            @Valid @RequestBody Employee employee) {

        employeeService.addEmployee(employee);
        return ResponseEntity.ok("successfully created a new employee");
    }

    // 2. Update employee
    @PutMapping("/update/{id}")
    public ResponseEntity<String> updateEmployee(
            @PathVariable ("id") String EmployeeId,
            @RequestBody Employee employee) {

        employeeService.updateEmployee(EmployeeId, employee);
        return ResponseEntity.ok("Employee updated successfully");
    }

    // 3. remove a employee detail
    @DeleteMapping("/remove/{id}")
    public ResponseEntity<String> delete(
            @PathVariable ("id") String EmployeeId) {

        employeeService.removeEmployee(EmployeeId);
        return ResponseEntity.ok("Employee removed successfully");
    }

    // 4.Delete All Employee
    @DeleteMapping("/remove/all")
    public ResponseEntity<String> removeAllEmployees(
            @RequestBody Confirmation confirmation) {

        if (!"yes".equalsIgnoreCase(confirmation.getConfirmation())) {
            return ResponseEntity.badRequest()
                    .body("Confirmation required. Send confirmation = yes");
        }

        employeeService.removeAll();
        return ResponseEntity.ok("All employees deleted successfully");
    }



    // 5.get all employees
    @GetMapping("/get/all")
    public ResponseEntity<List<Employee>> getAllEmployees() {

        return ResponseEntity.ok(employeeService.getAllEmployees());
    }
}