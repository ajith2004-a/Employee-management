package com.ajith.employee_management.controller;

import com.ajith.employee_management.entity.Employee;
import com.ajith.employee_management.service.EmployeeService;

import org.springframework.web.bind.annotation.*;
import java.util.List;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @PostMapping
public Employee addEmployee(@Valid @RequestBody Employee employee) {
    return employeeService.addEmployee(employee);
}
    @GetMapping
    public List<Employee> getAllEmployees() {
        return employeeService.getAllEmployees();
    }

    @GetMapping("/{id}")
public Employee getEmployeeById(@PathVariable Long id) {
    return employeeService.getEmployeeById(id)
            .orElseThrow(() -> new RuntimeException("Employee not found with ID: " + id));
}
    @PutMapping("/{id}")
public Employee updateEmployee(@PathVariable Long id,
                               @Valid @RequestBody Employee employee) {
    return employeeService.updateEmployee(id, employee);
}
    @DeleteMapping("/{id}")
    public String deleteEmployee(@PathVariable Long id) {
        employeeService.deleteEmployee(id);
        return "Employee deleted successfully";
    }
}