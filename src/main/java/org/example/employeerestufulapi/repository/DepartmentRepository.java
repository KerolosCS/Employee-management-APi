package org.example.employeerestufulapi.repository;

import org.example.employeerestufulapi.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartmentRepository
        extends JpaRepository<Department, Long> {
}