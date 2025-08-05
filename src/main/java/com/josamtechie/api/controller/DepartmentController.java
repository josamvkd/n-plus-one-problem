package com.josamtechie.api.controller;

import com.josamtechie.api.entity.Department;
import com.josamtechie.api.service.DepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/department")
public class DepartmentController
{

    private final DepartmentService service;

    @Autowired
    public DepartmentController(DepartmentService service)
    {
        this.service = service;
    }

    @PostMapping
    public Department createDepartment(@RequestBody Department department) {
        return service.saveDepartment(department);
    }

    @GetMapping
    public List<Department> getDepartment() {
        return service.getAllDepartment();
    }
}
