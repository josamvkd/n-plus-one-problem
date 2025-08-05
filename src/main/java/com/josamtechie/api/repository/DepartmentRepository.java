package com.josamtechie.api.repository;

import com.josamtechie.api.entity.Department;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface DepartmentRepository extends JpaRepository<Department, Long>
{
    // Comment the below code to replicate the N+1 issue

    @EntityGraph(attributePaths = "employees")
    List<Department> findAll();

//    @Query("SELECT d FROM Department d LEFT JOIN FETCH d.employees")
//    List<Department> fetchDepartmentWithEmployees();
}
