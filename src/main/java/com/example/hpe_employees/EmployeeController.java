package com.example.hpe_employees;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;

@RestController
public class EmployeeController {

    @Autowired
    private EmployeeManager employeeManager;

    @GetMapping("/employees")
    public Employees getEmployees() {
        return employeeManager.getAllEmployees();
    }

    @PostMapping("/employees")
    public ResponseEntity<Object> addEmployee(@RequestBody Employee employee) {
        employeeManager.addEmployee(employee);

        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(employee.getEmployee_id())
                .toUri();
        return ResponseEntity.created(location).build();
    }
}

/*package com.example.hpe_employees;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EmployeeController {

    @GetMapping("/employees")
    public Employees getEmployees() {

        Employees employees = new Employees();

        employees.getEmployeeList().add(new Employee("1", "Harsha", "Gupta", "harsha@example.com", "Software Engineer"));
        employees.getEmployeeList().add(new Employee("2", "Rohan", "Sharma", "rohan@example.com", "Cloud Architect"));
        employees.getEmployeeList().add(new Employee("3", "Ananya", "Verma", "ananya@example.com", "Data Analyst"));
        return employees;
    }
}*/
