package com.Payroll.service;

import com.Payroll.dao.SalaryStructureRepository;
import com.Payroll.dto.SalaryComponentDTO;
import com.Payroll.dto.SalaryStructureRequest;
import com.Payroll.exception.PayrollException;
import com.Payroll.exception.ResourceNotFoundException;
import com.Payroll.feign.EmployeeFeignClient;
import com.Payroll.model.SalaryStructure;
import feign.FeignException;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class SalaryStructureService {

    @Autowired
    private SalaryStructureRepository repository;

    @Autowired
    private EmployeeFeignClient employeeFeignClient;


    /*
     * HR sets salary structure (Full Replace Strategy)
     * Old components are deleted before saving new ones.
     */
    @Transactional
    public String saveSalaryStructure(SalaryStructureRequest request) {

        //  EMPLOYEE VALIDATION
        try {
            employeeFeignClient.validateEmployee(request.getEmployeeId());
        } catch (FeignException.NotFound ex) {
            throw new ResourceNotFoundException(
                    "Employee not found with id : " + request.getEmployeeId()
            );
        }

        if (request == null || request.getEmployeeId() == null) {
            throw new PayrollException("Invalid salary structure request");
        }

        String empId = request.getEmployeeId();

        if (request.getComponents() == null || request.getComponents().isEmpty()) {
            throw new PayrollException("Salary components cannot be empty");
        }

        // Delete old salary structure (full replace strategy)
        repository.deleteByEmployeeId(empId);

        List<SalaryStructure> entities = new ArrayList<>();

        for (SalaryComponentDTO dto : request.getComponents()) {

            if (dto.getComponentName() == null || dto.getType() == null) {
                throw new PayrollException("Component name and type are mandatory");
            }

            // Validate type
            if (!dto.getType().equalsIgnoreCase("EARNING") &&
                    !dto.getType().equalsIgnoreCase("DEDUCTION")) {
                throw new PayrollException(
                        "Invalid component type: " + dto.getType()
                );
            }

            // At least one of amount or percentage must be provided
            if (dto.getAmount() == null && dto.getPercentage() == null) {
                throw new PayrollException(
                        "Either amount or percentage must be provided for component: "
                                + dto.getComponentName()
                );
            }

            SalaryStructure entity = new SalaryStructure();

            entity.setEmployeeId(empId);
            entity.setComponentName(dto.getComponentName().toUpperCase());
            entity.setType(dto.getType().toUpperCase());
            entity.setAmount(dto.getAmount());
            entity.setPercentage(dto.getPercentage());

            entities.add(entity);
        }

        repository.saveAll(entities);

        return "Salary structure saved successfully for Employee: " + empId;
    }


     // Fetch salary structure

    public List<SalaryStructure> getSalaryStructure(String employeeId) {

        List<SalaryStructure> list =
                repository.findByEmployeeId(employeeId);

        if (list.isEmpty()) {
            throw new PayrollException(
                    "No salary structure found for employee: " + employeeId
            );
        }

        return list;
    }


     // Delete salary structure

    public void deleteSalaryStructure(String employeeId) {

        List<SalaryStructure> list =
                repository.findByEmployeeId(employeeId);

        if (list.isEmpty()) {
            throw new PayrollException(
                    "No salary structure found to delete for employee: "
                            + employeeId
            );
        }

        repository.deleteByEmployeeId(employeeId);
    }
}
