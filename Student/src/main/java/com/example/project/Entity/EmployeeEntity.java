package com.example.project.Entity;

import jakarta.persistence.*;
import jakarta.transaction.Transactional;

@Entity
@Transactional
@Table(name = "employeedetails")
public class EmployeeEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "emp_name",nullable = false)
    private String name;

    @Column(name = "department",nullable = false)
    private String department;

    @Column(name = "designation",nullable = false)
    private String designation;

    @Column(name = "email",nullable = false)
    private String email;

    // Constructors
    public EmployeeEntity() {}

    public EmployeeEntity(Long id, String name, String department, String designation, String email) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.designation = designation;
        this.email = email;
    }

    // Getters & Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getDesignation() {
        return designation;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
