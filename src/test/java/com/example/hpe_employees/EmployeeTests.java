package com.example.hpe_employees;


import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.ResponseEntity;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class EmployeeTests {

    @Mock
    private EmployeeManager employeeManager;

    @InjectMocks
    private EmployeeController employeeController;


    @Test
    public void testGetEmployees() {
        // Arrange
        Employees mockEmployees = new Employees();
        mockEmployees.getEmployeeList().add(new Employee("1", "Harsha", "Gupta", "harsha@example.com", "Software Engineer"));
        mockEmployees.getEmployeeList().add(new Employee("2", "Rohan", "Sharma", "rohan@example.com", "Cloud Architect"));

        when(employeeManager.getAllEmployees()).thenReturn(mockEmployees);

        // Act
        Employees result = employeeController.getEmployees();

        // Assert
        assertEquals(2, result.getEmployeeList().size());
        assertEquals("Harsha", result.getEmployeeList().get(0).getFirst_name());
    }

    @Test
    public void testAddEmployee() {
        // Arrange (Mock HTTP request needed for ServletUriComponentsBuilder)
        MockHttpServletRequest request = new MockHttpServletRequest();
        RequestContextHolder.setRequestAttributes(new ServletRequestAttributes(request));

        Employee newEmp = new Employee("4", "Karan", "Mehta", "karan@example.com", "DevOps Engineer");

        // Act
        ResponseEntity<Object> response = employeeController.addEmployee(newEmp);

        // Assert
        assertEquals(201, response.getStatusCode().value());
        assertTrue(response.getHeaders().getLocation().getPath().endsWith("/4"));
    }

    @Test
    public void testEmployeeManagerAddAndGet() {
        EmployeeManager manager = new EmployeeManager();
        int initialSize = manager.getAllEmployees().getEmployeeList().size();

        Employee emp = new Employee("5", "Neha", "Kapoor", "neha@example.com", "Product Manager");
        manager.addEmployee(emp);

        List<Employee> updatedList = manager.getAllEmployees().getEmployeeList();
        assertEquals(initialSize + 1, updatedList.size());
    }
}
