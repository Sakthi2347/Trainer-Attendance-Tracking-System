package com.examly.springapp.controller;

import com.examly.springapp.model.Employee;
import com.examly.springapp.service.EmployeeService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

import java.util.List;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    private static final Logger logger = LoggerFactory.getLogger(EmployeeController.class);
    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @GetMapping
    public ResponseEntity<List<Employee>> getAll() {
        logger.info("Fetching all employees");
        List<Employee> employees = employeeService.getAll();
        logger.info("Found {} employees", employees.size());
        return ResponseEntity.ok(employees);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Employee> getById(@PathVariable("id") Long id) {
        logger.info("Fetching employee with id: {}", id);
        Employee employee = employeeService.getById(id);
        if (employee != null) {
            logger.info("Found employee: {}", employee.getName());
            return ResponseEntity.ok(employee);
        } else {
            logger.warn("Employee not found with id: {}", id);
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<Employee> create(@Valid @RequestBody Employee employee) {
        logger.info("Creating new employee: {}", employee.getName());
        Employee savedEmployee = employeeService.save(employee);
        logger.info("Employee created successfully with id: {}", savedEmployee.getId());
        return ResponseEntity.ok(savedEmployee);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Employee> update(@PathVariable("id") Long id, @Valid @RequestBody Employee employee) {
        logger.info("Updating employee with id: {}", id);
        Employee updated = employeeService.update(id, employee);
        if (updated != null) {
            logger.info("Employee updated successfully: {}", updated.getName());
            return ResponseEntity.ok(updated);
        } else {
            logger.warn("Employee not found for update with id: {}", id);
            return ResponseEntity.notFound().build();
        }
    }
}