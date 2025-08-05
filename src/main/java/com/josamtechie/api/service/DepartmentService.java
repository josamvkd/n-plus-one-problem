package com.josamtechie.api.service;

import com.josamtechie.api.entity.Department;
import com.josamtechie.api.repository.DepartmentRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DepartmentService
{

    private final DepartmentRepository repository;

    @Autowired
    public DepartmentService(DepartmentRepository repository)
    {
        this.repository = repository;
    }

    @Transactional
    public Department saveDepartment(Department department) {
        if (department.getEmployees() != null) {
            department.getEmployees()
                    .forEach(employee ->
                            employee.setDepartment(department));
        }
        return repository.save(department);
    }

//    public Department getDepartment(Long id) {
//        return repository.findById(id)
//                .orElseThrow(() ->
//                        new RuntimeException("Exception occurred while fetching department : " + id));
//    }

    // Using @EntityGraph
    public List<Department> getAllDepartment() {
        return repository.findAll();
    }


    // Using JOIN FETCH query
//    public List<Department> getAllDepartment() {
//        return repository.fetchDepartmentWithEmployees();
//    }
}
