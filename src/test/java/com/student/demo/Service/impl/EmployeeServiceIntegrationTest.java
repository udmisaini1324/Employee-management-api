package com.student.demo.Service.impl;

import com.student.demo.Dto.EmployeeDto;
import com.student.demo.Exception.ResourceNotFoundException;
import com.student.demo.Service.EmployeeService;
import org.springframework.data.domain.Page;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
@Transactional
class EmployeeServiceIntegrationTest {

    @Autowired
    private EmployeeService employeeService;

    @Test
    void createEmployee_shouldSaveEmployeeInDatabase() {

        // Given
        EmployeeDto employeeDto = new EmployeeDto(
                null,
                "Udmi",
                "Saini",
                "udmi@gmail.com"
        );

        // When
        EmployeeDto savedEmployee =
                employeeService.createEmployee(employeeDto);

        // Then
        assertNotNull(savedEmployee.getId());

        assertEquals("Udmi", savedEmployee.getFirstName());
        assertEquals("Saini", savedEmployee.getLastName());
        assertEquals("udmi@gmail.com", savedEmployee.getEmail());
    }
    @Test
    void getEmployeeById_shouldReturnEmployeeFromDatabase() {

        // Given
        EmployeeDto input = new EmployeeDto(
                null,
                "Rahul",
                "Sharma",
                "rahul@gmail.com"
        );

        // When
        EmployeeDto saved = employeeService.createEmployee(input);

        EmployeeDto found =
                employeeService.getEmployeeById(saved.getId());

        // Then
        assertNotNull(found);
        assertEquals(saved.getId(), found.getId());
        assertEquals("Rahul", found.getFirstName());
        assertEquals("Sharma", found.getLastName());
        assertEquals("rahul@gmail.com", found.getEmail());
    }
    @Test
    void getEmployeeById_shouldThrowExceptionWhenEmployeeNotFound() {

        // When & Then
        assertThrows(
                ResourceNotFoundException.class,
                () -> employeeService.getEmployeeById(Long.MAX_VALUE)
        );
    }@Test
    void updateEmployee_shouldUpdateEmployeeInDatabase() {

        // Given: Create employee
        EmployeeDto input = new EmployeeDto(
                null,
                "Rahul",
                "Sharma",
                "rahul@gmail.com"
        );

        EmployeeDto saved = employeeService.createEmployee(input);

        // When: Update employee
        EmployeeDto updatedInput = new EmployeeDto(
                saved.getId(),
                "Rahul",
                "Verma",
                "rahul.verma@gmail.com"
        );

        EmployeeDto updated = employeeService.updateEmployee(
                saved.getId(),
                updatedInput
        );

        // Then: Verify updated data
        assertEquals(saved.getId(), updated.getId());
        assertEquals("Rahul", updated.getFirstName());
        assertEquals("Verma", updated.getLastName());
        assertEquals("rahul.verma@gmail.com", updated.getEmail());
    }
    @Test
    void deleteEmployee_shouldDeleteEmployeeFromDatabase() {

        // Given: Create employee
        EmployeeDto input = new EmployeeDto(
                null,
                "Aman",
                "Kumar",
                "aman@gmail.com"
        );

        EmployeeDto saved = employeeService.createEmployee(input);

        // When: Delete employee
        employeeService.deleteEmployee(saved.getId());

        // Then: Verify employee no longer exists
        assertThrows(
                ResourceNotFoundException.class,
                () -> employeeService.getEmployeeById(saved.getId())
        );
    }@Test
    void getAllEmployees_shouldReturnEmployeesFromDatabase() {

        // Given: Create employees
        employeeService.createEmployee(
                new EmployeeDto(null, "Aman", "Kumar", "aman@gmail.com")
        );

        employeeService.createEmployee(
                new EmployeeDto(null, "Rahul", "Sharma", "rahul@gmail.com")
        );

        // When: Fetch employees
        Page<EmployeeDto> result = employeeService.getAllEmployees(
                0, 10, "firstName", "asc"
        );

        // Then
        assertNotNull(result);
        assertTrue(result.getTotalElements() >= 2);
        assertEquals(10, result.getSize());
    }@Test
    void searchEmployees_shouldReturnMatchingEmployeesFromDatabase() {

        // Given
        employeeService.createEmployee(
                new EmployeeDto(null, "Aman", "Kumar", "aman@gmail.com")
        );

        employeeService.createEmployee(
                new EmployeeDto(null, "Rahul", "Sharma", "rahul@gmail.com")
        );

        // When
        Page<EmployeeDto> result = employeeService.searchEmployees(
                "Aman", 0, 10, "firstName", "asc"
        );

        // Then
        assertNotNull(result);
        assertEquals(1, result.getTotalElements());
        assertEquals("Aman", result.getContent().get(0).getFirstName());
    }
}