package com.example.service;

import java.util.List;

import com.example.model.Employee;

public interface EmployeeService {
    void save(Employee e);
    List<Employee> getAll();
    Employee getById(int id);
    void update(Employee e);
    void delete(int id);
}
