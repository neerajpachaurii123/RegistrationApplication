package com.example.action;

import org.springframework.beans.factory.annotation.Autowired;

import com.example.model.Employee;
import com.example.service.EmployeeService;
import com.opensymphony.xwork2.ActionSupport;

public class EditEmployeeAction extends ActionSupport {

    @Autowired
    private EmployeeService service;

    private int id;
    private Employee employee;

    public String execute() {
        employee = service.getById(id);
        return SUCCESS;
    }

    // GETTER SETTER
    public void setId(int id) { this.id = id; }
    public Employee getEmployee() { return employee; }
}
