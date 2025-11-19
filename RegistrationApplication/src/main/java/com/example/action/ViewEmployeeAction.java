package com.example.action;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import com.example.model.Employee;
import com.example.service.EmployeeService;
import com.opensymphony.xwork2.ActionSupport;

public class ViewEmployeeAction extends ActionSupport {

    @Autowired
    private EmployeeService service;

    private List<Employee> employees;

    public String execute() {
        employees = service.getAll();
        return SUCCESS;
    }
    
    public ViewEmployeeAction()
    {
    	
    }

    public List<Employee> getEmployees() { return employees; }
}

