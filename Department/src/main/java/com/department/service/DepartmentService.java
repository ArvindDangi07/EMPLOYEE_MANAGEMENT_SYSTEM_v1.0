package com.department.service;

import com.department.dao.DepartmentRepo;
import com.department.model.Department;
import com.department.response.DepartmentNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Random;

@Service
public class DepartmentService {

    @Autowired
    private DepartmentRepo repository;


    // 1.create new department handler
    public Department createDepartment(Department dept) {
        return repository.save(dept);
    }

    // 2.get all handler
    public List<Department> getAll() {
        return repository.findAll();
    }

    // 3.get particular department handler
    public Department getByDepartmentId(String departmentId) {
        return repository.findByDepartmentId(departmentId)
                .orElseThrow(() -> new DepartmentNotFoundException("Department not found"));
    }

    // 4.update department handler
    public Department update(String departmentId, Department updated) {
        Department dept = getByDepartmentId(departmentId);
        dept.setDepartmentName(updated.getDepartmentName());
        dept.setDepartmentHead(updated.getDepartmentHead());
        return repository.save(dept);
    }

    // 5.remove department handler
    public void remove(String departmentId) {
        Department department = getByDepartmentId(departmentId);
        repository.delete(department);
    }


    // 6.get Departments By OrganizationId
    public List<Department> getByDepartmentsByOrganizationId(String organizationId) {
        return repository.findByOrganizationId(organizationId);
    }

}
