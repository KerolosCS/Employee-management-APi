package org.example.employeerestufulapi.controller;

import jakarta.validation.Valid;
import org.example.employeerestufulapi.DTOs.CreateEmployeeRequest;
import org.example.employeerestufulapi.DTOs.EmployeeResponse;
import org.example.employeerestufulapi.entity.Employee;
import org.example.employeerestufulapi.service.EmployeeService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @GetMapping
    public List<Employee> getAllEmployees() {
        return employeeService.getAllEmployees();
    }

    @PostMapping
    public EmployeeResponse createEmployee(
            @Valid @RequestBody CreateEmployeeRequest request) {

        Employee savedEmployee =
                employeeService.createEmployee(request);

        return new EmployeeResponse(
                savedEmployee.getId(),
                savedEmployee.getName(),
                savedEmployee.getEmail()
        );
    }
    @GetMapping("/{id}")
    public Employee getEmployeeById(@PathVariable Long id) {
        return employeeService.getEmployeeById(id);
    }

    @PutMapping("/{id}")
    public Employee updateEmployee(
            @PathVariable Long id,
            @RequestBody Employee employee) {

        return employeeService.updateEmployee(id, employee);
    }

    @DeleteMapping("/{id}")
    public void deleteEmployee(@PathVariable Long id) {
        employeeService.deleteEmployee(id);
    }
    @GetMapping("/email")
    public Employee getEmployeeByEmail(
            @RequestParam String value) {

        return employeeService.getEmployeeByEmail(value);
    }
}