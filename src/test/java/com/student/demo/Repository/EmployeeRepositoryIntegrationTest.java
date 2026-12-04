package com.student.demo.Repository;

import com.student.demo.Entity.Employee;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
class EmployeeRepositoryIntegrationTest {

    @Autowired
    private EmployeeRepository employeeRepository;

    @Test
    void saveEmployee_shouldSaveEmployeeInDatabase() {

        // Given
        Employee employee = new Employee(
                null,
                "Udmi",
                "Saini",
                "udmi@gmail.com"
        );

        // When
        Employee savedEmployee = employeeRepository.save(employee);

        // Then
        assertNotNull(savedEmployee.getId());

        assertEquals("Udmi", savedEmployee.getFirstName());
        assertEquals("Saini", savedEmployee.getLastName());
        assertEquals("udmi@gmail.com", savedEmployee.getEmail());
    }
    @Test
    void findEmployeeById_shouldReturnEmployee() {

        // Given
        Employee employee = new Employee(
                null,
                "Rahul",
                "Sharma",
                "rahul@gmail.com"
        );

        Employee savedEmployee = employeeRepository.save(employee);

        // When
        Employee foundEmployee = employeeRepository
                .findById(savedEmployee.getId())
                .orElse(null);

        // Then
        assertNotNull(foundEmployee);
        assertEquals(savedEmployee.getId(), foundEmployee.getId());
        assertEquals("Rahul", foundEmployee.getFirstName());
        assertEquals("Sharma", foundEmployee.getLastName());
    }
    @Test
    void deleteEmployee_shouldRemoveEmployeeFromDatabase() {

        // Given
        Employee employee = new Employee(
                null,
                "Rahul",
                "Sharma",
                "rahul@gmail.com"
        );

        Employee savedEmployee = employeeRepository.save(employee);

        Long employeeId = savedEmployee.getId();

        // When
        employeeRepository.deleteById(employeeId);

        // Then
        assertFalse(employeeRepository.existsById(employeeId));
    }
    @Test
    void updateEmployee_shouldUpdateEmployeeInDatabase() {

        // Given
        Employee employee = new Employee(
                null,
                "Rahul",
                "Sharma",
                "rahul@gmail.com"
        );

        Employee savedEmployee = employeeRepository.save(employee);

        // When
        savedEmployee.setFirstName("Udmi");
        savedEmployee.setLastName("Saini");
        savedEmployee.setEmail("udmi@gmail.com");

        Employee updatedEmployee = employeeRepository.save(savedEmployee);

        // Then
        Employee foundEmployee = employeeRepository
                .findById(updatedEmployee.getId())
                .orElse(null);

        assertNotNull(foundEmployee);
        assertEquals("Udmi", foundEmployee.getFirstName());
        assertEquals("Saini", foundEmployee.getLastName());
        assertEquals("udmi@gmail.com", foundEmployee.getEmail());
    }
    @Test
    void findAllEmployees_shouldReturnAllEmployees() {

        // Given
        Employee employee1 = new Employee(
                null, "Udmi", "Saini", "udmi@gmail.com"
        );

        Employee employee2 = new Employee(
                null, "Rahul", "Sharma", "rahul@gmail.com"
        );

        employeeRepository.save(employee1);
        employeeRepository.save(employee2);

        // When
        List<Employee> employees = employeeRepository.findAll();

        // Then
        assertTrue(employees.size() >= 2);

        assertTrue(employees.stream()
                .anyMatch(e -> e.getEmail().equals("udmi@gmail.com")));

        assertTrue(employees.stream()
                .anyMatch(e -> e.getEmail().equals("rahul@gmail.com")));
    }
    @Test
    void searchEmployees_shouldReturnMatchingEmployees() {

        // Given
        employeeRepository.save(
                new Employee(null, "Udmi", "Saini", "udmi@gmail.com")
        );

        employeeRepository.save(
                new Employee(null, "Rahul", "Sharma", "rahul@gmail.com")
        );

        Pageable pageable = PageRequest.of(0, 5);

        // When.\mvnw.cmd -Dtest=EmployeeRepositoryIntegrationTest test
        Page<Employee> result =
                employeeRepository
                        .findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCaseOrEmailContainingIgnoreCase(
                                "Udmi", "Saini", "Udmi@gmail.com", pageable
                        );

        // Then
        assertEquals(2, result.getTotalElements());
        assertEquals("Udmi", result.getContent().get(0).getFirstName());
    }
}