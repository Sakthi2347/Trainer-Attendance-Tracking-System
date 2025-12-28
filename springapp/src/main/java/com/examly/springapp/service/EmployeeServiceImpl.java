package com.examly.springapp.service;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Employee;
import com.examly.springapp.repository.EmployeeRepository;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    private static final Logger logger = LoggerFactory.getLogger(EmployeeServiceImpl.class);
    private final EmployeeRepository employeeRepository;

    public EmployeeServiceImpl(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    @Override
    public List<Employee> getAll() {
        logger.debug("Executing: getAll");
        List<Employee> employees = employeeRepository.findAll();
        logger.debug("Completed: getAll - Found {} employees", employees.size());
        return employees;
    }

    @Override
    public Employee getById(Long id) {
        logger.debug("Executing: getById with id: {}", id);
        Employee employee = employeeRepository.findById(id).orElse(null);
        logger.debug("Completed: getById");
        return employee;
    }

    @Override
    public Employee save(Employee employee) {
        logger.debug("Executing: save");
        Employee savedEmployee = employeeRepository.save(employee);
        logger.debug("Completed: save");
        return savedEmployee;
    }

    @Override
    public Employee update(Long id, Employee employee) {
        logger.debug("Executing: update with id: {}", id);
        if (employeeRepository.existsById(id)) {
            employee.setId(id);
            Employee updatedEmployee = employeeRepository.save(employee);
            logger.debug("Completed: update");
            return updatedEmployee;
        }
        logger.debug("Completed: update - Employee not found");
        return null;
    }
}