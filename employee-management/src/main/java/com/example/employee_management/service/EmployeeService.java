package com.example.employee_management.service;

import com.example.employee_management.dao.EmployeeDao;
import com.example.employee_management.entity.Employee;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeDao employeeDao;

    private String addEmployee(Employee emp) {
        employeeDao.saveEmployee(emp);
        return "Employee added successfully";
    }



}
