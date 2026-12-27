package com.example.hpe_employees;

import org.springframework.stereotype.Repository;

@Repository
public class EmployeeManager {

    private static Employees list = new Employees();

    static {
        list.getEmployeeList().add(new Employee("1", "Harsha", "Gupta", "harsha@example.com", "Software Engineer"));
        list.getEmployeeList().add(new Employee("2", "Rohan", "Sharma", "rohan@example.com", "Cloud Architect"));
        list.getEmployeeList().add(new Employee("3", "Ananya", "Verma", "ananya@example.com", "Data Analyst"));
    }

    public Employees getAllEmployees() {
        return list;
    }

    public void addEmployee(Employee employee) {
        list.getEmployeeList().add(employee);
    }
}

