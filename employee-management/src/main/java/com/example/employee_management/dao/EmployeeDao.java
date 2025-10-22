package com.example.employee_management.dao;

import com.example.employee_management.entity.Employee;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class EmployeeDao {
    private SessionFactory factory;

    public EmployeeDao() {
        factory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
    }
    public void saveEmployee(Employee emp) {
        Session session = factory.openSession();
        session.beginTransaction();
        session.persist(emp);
        session.getTransaction().commit();
        session.close();
    }

    public List<Employee> getAllEmployees() {
        Session session = factory.openSession();
        List<Employee> list = session.createQuery("from Employee", Employee.class).list();
        session.close();
        return list;
    }

    public Employee getEmployeeById(int id) {
        Session session = factory.openSession();
        Employee emp = session.get(Employee.class, id);
        session.close();
        return emp;
    }

    public void updateEmployee(Employee emp) {
        Session session = factory.openSession();
        session.beginTransaction();
        session.merge(emp);
        session.getTransaction().commit();
        session.close();
    }

    public void deleteEmployee(int id) {
        Session session = factory.openSession();
        session.beginTransaction();
        Employee emp = session.get(Employee.class, id);
        if (emp != null) session.remove(emp);
        session.getTransaction().commit();
        session.close();
    }
}
