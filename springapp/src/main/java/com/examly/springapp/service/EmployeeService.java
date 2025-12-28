package com.examly.springapp.service;

import java.util.List;
import com.examly.springapp.model.Employee;

public interface EmployeeService {
    List<Employee> getAll();
    Employee getById(Long id);
    Employee save(Employee employee);
    Employee update(Long id, Employee employee);
}