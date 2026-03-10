package com.Employee.service;

import com.Employee.dao.EmployeeRepository;
import com.Employee.model.Employee;
import com.Employee.response.EmployeeNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Random;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;


    // 1.create employee handler
    public Employee addEmployee(Employee employee) {

        String empId = "EMP" + (1000 + new Random().nextInt(9000));
        employee.setEmployeeId(empId);
        return employeeRepository.save(employee);
    }



    // 2.update employee handler
    public Employee updateEmployee(String employeeId, Employee updatedEmployee) {

        Employee employee = employeeRepository.findByEmployeeId(employeeId)
                .orElseThrow(() -> new EmployeeNotFoundException("Employee not found with employee id: " + employeeId));

        employee.setEmployeeAddress(updatedEmployee.getEmployeeAddress());
        employee.setEmployeeName(updatedEmployee.getEmployeeName());
        employee.setEmployeeSalary(updatedEmployee.getEmployeeSalary());
        employee.setDepartmentId(updatedEmployee.getDepartmentId());
        employee.setEmployeeDesignation(updatedEmployee.getEmployeeDesignation());
        employee.setEmployeeEmail(updatedEmployee.getEmployeeEmail());
        employee.setEmployeePhone(updatedEmployee.getEmployeePhone());
        employee.setEmployeeRole(updatedEmployee.getEmployeeRole());

        return employeeRepository.save(employee);
    }


    // 3.remove employee handler
    public void removeEmployee(String employeeId) {

        Employee employee = employeeRepository
                .findByEmployeeId(employeeId)
                .orElseThrow(() -> new EmployeeNotFoundException("Employee not found with employee id: " + employeeId));

        employeeRepository.delete(employee);
    }



    // 4.remove all employees handler
    public void removeAll()
    {
        employeeRepository.deleteAll();
    }


    // 5.get single employee by employeeId
    public Employee getEmployeeByEmployeeId(String employeeId) {

        return employeeRepository
                .findByEmployeeId(employeeId)
                .orElseThrow(() -> new EmployeeNotFoundException("Employee not found"));
    }


    // 6.get all employees
    public List<Employee> getAllEmployees()
    {

        return employeeRepository.findAll();
    }

    // 7.get employees by Department Id
    public List<Employee> getEmployeesByDepartmentId(String departmentId)
    {
        return employeeRepository.findByDepartmentId(departmentId)
                .orElseThrow(() -> new EmployeeNotFoundException("Employees not found with departmentId: " + departmentId));
    }






}
