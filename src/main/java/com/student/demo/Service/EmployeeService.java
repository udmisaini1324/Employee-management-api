package com.student.demo.Service;

import com.student.demo.Dto.EmployeeDto;
import org.springframework.data.domain.Page;

import java.util.List;

public interface EmployeeService {
    EmployeeDto createEmployee(EmployeeDto employeeDto);

    EmployeeDto getEmployeeById(Long id);
    Page<EmployeeDto> getAllEmployees(
            int pageNumber,
            int pageSize,
            String sortBy,
            String sortDirection
    );
    EmployeeDto updateEmployee(Long id , EmployeeDto updateEmployeeDto);
    void deleteEmployee(Long id);

    Page<EmployeeDto> searchEmployees(
            String keyword,
            int pageNumber,
            int pageSize,
            String sortBy,
            String sortDirection
    );
}
