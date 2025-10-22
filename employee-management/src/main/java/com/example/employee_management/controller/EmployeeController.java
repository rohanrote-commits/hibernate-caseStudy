package com.example.employee_management.controller;

import com.example.employee_management.dao.EmployeeDao;
import com.example.employee_management.entity.Employee;
import com.example.employee_management.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    @Autowired
    private EmployeeDao employeeDao;

    @Autowired
    private EmployeeService employeeService;

    @PostMapping
    public String addEmployee(@RequestBody Employee emp) {
        employeeDao.saveEmployee(emp);
        return "Employee added successfully";
    }

    @GetMapping
    public List<Employee> getAll() {
        return employeeDao.getAllEmployees();
    }

    @GetMapping("/{id}")
    public Employee getById(@PathVariable int id) {
        return employeeDao.getEmployeeById(id);
    }

    @PutMapping
    public String updateEmployee(@RequestBody Employee emp) {
        employeeDao.updateEmployee(emp);
        return "Employee updated successfully";
    }

    @DeleteMapping("/{id}")
    public String deleteEmployee(@PathVariable int id) {
        employeeDao.deleteEmployee(id);
        return "Employee deleted successfully";
    }
}