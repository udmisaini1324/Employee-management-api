
package com.student.demo.Service.impl;

import com.student.demo.Dto.EmployeeDto;
import com.student.demo.Entity.Employee;
import com.student.demo.Exception.ResourceNotFoundException;
import com.student.demo.Repository.EmployeeRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.*;
import org.springframework.data.domain.PageImpl;


import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EmployeeServiceImplTest {

    @Mock
    private EmployeeRepository employeeRepository;

    @InjectMocks
    private EmployeeServiceImpl employeeService;

    @Test
    void createEmployee_shouldReturnSavedEmployee() {

        // Given
        EmployeeDto inputDto = new EmployeeDto(
                null, "Udmi", "Saini", "udmi@gmail.com"
        );

        Employee savedEmployee = new Employee(
                1L, "Udmi", "Saini", "udmi@gmail.com"
        );

        when(employeeRepository.save(any(Employee.class)))
                .thenReturn(savedEmployee);

        // When
        EmployeeDto result = employeeService.createEmployee(inputDto);

        // Then
        assertEquals(1L, result.getId());
        assertEquals("Udmi", result.getFirstName());
        assertEquals("Saini", result.getLastName());
        assertEquals("udmi@gmail.com", result.getEmail());

        verify(employeeRepository).save(any(Employee.class));
    }

    @Test
    void getEmployeeById_shouldReturnEmployee() {

        // Given
        Employee employee = new Employee(
                1L, "Udmi", "Saini", "udmi@gmail.com"
        );

        when(employeeRepository.findById(1L))
                .thenReturn(Optional.of(employee));

        // When
        EmployeeDto result = employeeService.getEmployeeById(1L);

        // Then
        assertEquals(1L, result.getId());
        assertEquals("Udmi", result.getFirstName());
        assertEquals("Saini", result.getLastName());
        assertEquals("udmi@gmail.com", result.getEmail());

        verify(employeeRepository).findById(1L);
    }

    @Test
    void getEmployeeById_shouldThrowExceptionWhenEmployeeNotFound() {

        // Given
        when(employeeRepository.findById(99L))
                .thenReturn(Optional.empty());

        // When + Then
        assertThrows(
                ResourceNotFoundException.class,
                () -> employeeService.getEmployeeById(99L)
        );

        // Verify
        verify(employeeRepository).findById(99L);
    }

    @Test
    void updateEmployee_shouldReturnUpdatedEmployee() {

        // Given
        Employee existingEmployee = new Employee(
                1L, "Old", "Name", "old@gmail.com"
        );

        EmployeeDto updatedDto = new EmployeeDto(
                1L, "Udmi", "Saini", "udmi@gmail.com"
        );

        Employee updatedEmployee = new Employee(
                1L, "Udmi", "Saini", "udmi@gmail.com"
        );

        when(employeeRepository.findById(1L))
                .thenReturn(Optional.of(existingEmployee));

        when(employeeRepository.save(any(Employee.class)))
                .thenReturn(updatedEmployee);

        // When
        EmployeeDto result = employeeService.updateEmployee(1L, updatedDto);

        // Then
        assertEquals(1L, result.getId());
        assertEquals("Udmi", result.getFirstName());
        assertEquals("Saini", result.getLastName());
        assertEquals("udmi@gmail.com", result.getEmail());

        verify(employeeRepository).findById(1L);
        verify(employeeRepository).save(any(Employee.class));
    }

    @Test
    void updateEmployee_shouldThrowExceptionWhenEmployeeNotFound() {

        // Given
        EmployeeDto updatedDto = new EmployeeDto(
                99L, "Udmi", "Saini", "udmi@gmail.com"
        );

        when(employeeRepository.findById(99L))
                .thenReturn(Optional.empty());

        // When + Then
        assertThrows(
                ResourceNotFoundException.class,
                () -> employeeService.updateEmployee(99L, updatedDto)
        );

        // Verify
        verify(employeeRepository).findById(99L);

        // Employee not found, so save should never execute
        verify(employeeRepository, never()).save(any(Employee.class));
    }

    @Test
    void deleteEmployee_shouldDeleteEmployee() {

        // Given
        Employee employee = new Employee(
                1L, "Udmi", "Saini", "udmi@gmail.com"
        );

        when(employeeRepository.findById(1L))
                .thenReturn(Optional.of(employee));

        // When
        assertDoesNotThrow(
                () -> employeeService.deleteEmployee(1L)
        );

        // Then
        verify(employeeRepository).findById(1L);
        verify(employeeRepository).deleteById(1L);
    }

    @Test
    void deleteEmployee_shouldThrowExceptionWhenEmployeeNotFound() {

        // Given
        when(employeeRepository.findById(99L))
                .thenReturn(Optional.empty());

        // When + Then
        assertThrows(
                ResourceNotFoundException.class,
                () -> employeeService.deleteEmployee(99L)
        );

        // Verify
        verify(employeeRepository).findById(99L);
        verify(employeeRepository, never()).deleteById(99L);
    }

    @Test
    void getAllEmployees_shouldReturnEmployeePage() {

        // Given
        Employee employee1 = new Employee(
                1L, "Udmi", "Saini", "udmi@gmail.com"
        );

        Employee employee2 = new Employee(
                2L, "Rahul", "Sharma", "rahul@gmail.com"
        );

        List<Employee> employees = List.of(employee1, employee2);

        Pageable pageable = PageRequest.of(
                0, 5, Sort.by("firstName").ascending()
        );

        Page<Employee> employeePage = new PageImpl<>(
                employees, pageable, employees.size()
        );

        when(employeeRepository.findAll(any(Pageable.class)))
                .thenReturn(employeePage);

        // When
        Page<EmployeeDto> result = employeeService.getAllEmployees(
                0, 5, "firstName", "asc"
        );

        // Then
        assertEquals(2, result.getContent().size());
        assertEquals("Udmi", result.getContent().get(0).getFirstName());
        assertEquals("Rahul", result.getContent().get(1).getFirstName());

        verify(employeeRepository).findAll(any(Pageable.class));
    }

    @Test
    void searchEmployees_shouldReturnMatchingEmployees() {

        // Given
        Employee employee1 = new Employee(
                1L, "Udmi", "Saini", "udmi@gmail.com"
        );

        Employee employee2 = new Employee(
                2L, "Rahul", "Sharma", "rahul@gmail.com"
        );

        List<Employee> employees = List.of(employee1, employee2);

        Pageable pageable = PageRequest.of(
                0, 5, Sort.by("firstName").ascending()
        );

        Page<Employee> employeePage = new PageImpl<>(
                employees, pageable, employees.size()
        );

        when(employeeRepository
                .findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCaseOrEmailContainingIgnoreCase(
                        "Udmi", "Udmi", "Udmi", pageable
                )).thenReturn(employeePage);

        // When
        Page<EmployeeDto> result = employeeService.searchEmployees(
                "Udmi", 0, 5, "firstName", "asc"
        );

        // Then
        assertEquals(2, result.getContent().size());
        assertEquals("Udmi", result.getContent().get(0).getFirstName());
        assertEquals("Rahul", result.getContent().get(1).getFirstName());

        verify(employeeRepository).findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCaseOrEmailContainingIgnoreCase(
                "Udmi", "Udmi", "Udmi", pageable
        );
    }

    @Test
    void searchEmployees_shouldReturnEmptyPageWhenNoMatch() {

        // Given
        Pageable pageable = PageRequest.of(
                0, 5, Sort.by("firstName").ascending()
        );

        Page<Employee> emptyPage = Page.empty(pageable);

        when(employeeRepository
                .findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCaseOrEmailContainingIgnoreCase(
                        "Unknown", "Unknown", "Unknown", pageable
                )).thenReturn(emptyPage);

        // When
        Page<EmployeeDto> result = employeeService.searchEmployees(
                "Unknown", 0, 5, "firstName", "asc"
        );

        // Then
        assertTrue(result.isEmpty());
        assertEquals(0, result.getTotalElements());
        assertEquals(0, result.getContent().size());

        verify(employeeRepository)
                .findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCaseOrEmailContainingIgnoreCase(
                        "Unknown", "Unknown", "Unknown", pageable
                );
    }
}

