package com.examly.springapp.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "employees")
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Employee code is required")
    @Column(unique = true, name = "emp_code")
    private String empCode;
    
    @NotBlank(message = "Name is required")
    private String name;                        
    
    @Email(message = "Email should be valid")
    @Column(unique = true)
    private String email;
    
    private String department;

    public Employee() {
    }

    public Employee(String empCode, String name, String email, String department) {
        this.empCode = empCode;
        this.name = name;
        this.email = email;
        this.department = department;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getEmpCode() {
        return empCode;
    }

    public void setEmpCode(String empCode) {
        this.empCode = empCode;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    @Override
    public String toString() {
        return "Employee{" + "id=" + id + ", empCode='" + empCode + '\'' + ", name='" + name + '\'' + ", email='" + email + '\'' + ", department='" + department + '\'' + '}';
    }
}