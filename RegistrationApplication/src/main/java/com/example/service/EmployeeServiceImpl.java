package com.example.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.dao.EmployeeDAO;
import com.example.model.Employee;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    @Autowired
    private EmployeeDAO dao;

    public void save(Employee e) { dao.save(e); }
    public List<Employee> getAll() { return dao.getAll(); }
    public Employee getById(int id) { return dao.getById(id); }
    public void update(Employee e) { dao.update(e); }
    public void delete(int id) { dao.delete(id); }
}
