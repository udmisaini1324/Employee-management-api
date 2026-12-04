package com.student.demo.Controller;

import com.student.demo.Service.EmployeeService;
import org.springframework.http.MediaType;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.ArgumentMatchers.any;
import org.springframework.data.domain.Sort;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.mockito.ArgumentMatchers.eq;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.mockito.Mockito.verify;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;

import com.student.demo.Dto.EmployeeDto;

import static org.mockito.Mockito.when;
import static org.mockito.ArgumentMatchers.any;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;


@WebMvcTest(EmployeeController.class)
class EmployeeControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private EmployeeService employeeService;

    @Test
    void createEmployee_shouldReturn201Created() throws Exception {

        // Given
        EmployeeDto employeeDto = new EmployeeDto(
                1L,
                "Udmi",
                "Saini",
                "udmi@gmail.com"
        );

        when(employeeService.createEmployee(any(EmployeeDto.class)))
                .thenReturn(employeeDto);

        // When & Then
        mockMvc.perform(post("/api/employee/create")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                    {
                        "firstName": "Udmi",
                        "lastName": "Saini",
                        "email": "udmi@gmail.com"
                    }
                    """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.firstName").value("Udmi"))
                .andExpect(jsonPath("$.email").value("udmi@gmail.com"));
    }
    @Test
    void getEmployee_shouldReturn200OK() throws Exception {

        // Given
        EmployeeDto employeeDto = new EmployeeDto(
                1L,
                "Udmi",
                "Saini",
                "udmi@gmail.com"
        );

        when(employeeService.getEmployeeById(1L))
                .thenReturn(employeeDto);

        // When & Then
        mockMvc.perform(get("/api/employee/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.firstName").value("Udmi"))
                .andExpect(jsonPath("$.lastName").value("Saini"))
                .andExpect(jsonPath("$.email").value("udmi@gmail.com"));
    }
    @Test
    void getAllEmployees_shouldReturn200OK() throws Exception {

        // Given
        EmployeeDto employee1 = new EmployeeDto(
                1L, "Udmi", "Saini", "udmi@gmail.com"
        );

        EmployeeDto employee2 = new EmployeeDto(
                2L, "Rahul", "Sharma", "rahul@gmail.com"
        );

        Pageable pageable = PageRequest.of(
                0, 5, Sort.by("firstName").ascending()
        );

        Page<EmployeeDto> employeePage = new PageImpl<>(
                List.of(employee1, employee2), pageable, 2
        );

        when(employeeService.getAllEmployees(0, 5, "firstName", "asc"))
                .thenReturn(employeePage);

        // When & Then
        mockMvc.perform(get("/api/employee/get")
                        .param("pageNumber", "0")
                        .param("pageSize", "5")
                        .param("sortBy", "firstName")
                        .param("sortDirection", "asc"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content.length()").value(2))
                .andExpect(jsonPath("$.content[0].firstName").value("Udmi"))
                .andExpect(jsonPath("$.content[1].firstName").value("Rahul"));
    }
    @Test
    void updateEmployee_shouldReturn200OK() throws Exception {

        // Given
        EmployeeDto updatedEmployee = new EmployeeDto(
                1L,
                "Udmi",
                "Saini",
                "udmi@gmail.com"
        );

        when(employeeService.updateEmployee(
                eq(1L), any(EmployeeDto.class)
        )).thenReturn(updatedEmployee);

        // When & Then
        mockMvc.perform(put("/api/employee/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                    {
                        "firstName": "Udmi",
                        "lastName": "Saini",
                        "email": "udmi@gmail.com"
                    }
                    """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.firstName").value("Udmi"))
                .andExpect(jsonPath("$.email").value("udmi@gmail.com"));
    }
    @Test
    void deleteEmployee_shouldReturn200OK() throws Exception {

        mockMvc.perform(delete("/api/employee/1"))
                .andExpect(status().isOk())
                .andExpect(content().string("Employee deleted successfully"));

        verify(employeeService).deleteEmployee(1L);
    }
    @Test
    void searchEmployees_shouldReturn200OK() throws Exception {

        EmployeeDto employee1 = new EmployeeDto(
                1L, "Udmi", "Saini", "udmi@gmail.com"
        );

        EmployeeDto employee2 = new EmployeeDto(
                2L, "Udmi", "Sharma", "udmi2@gmail.com"
        );

        Pageable pageable = PageRequest.of(
                0, 5, Sort.by("firstName").ascending()
        );

        Page<EmployeeDto> employeePage = new PageImpl<>(
                List.of(employee1, employee2), pageable, 2
        );

        when(employeeService.searchEmployees(
                "Udmi", 0, 5, "firstName", "asc"
        )).thenReturn(employeePage);

        mockMvc.perform(get("/api/employee/search")
                        .param("keyword", "Udmi")
                        .param("pageNumber", "0")
                        .param("pageSize", "5")
                        .param("sortBy", "firstName")
                        .param("sortDirection", "asc"))

                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content.length()").value(2))
                .andExpect(jsonPath("$.content[0].firstName").value("Udmi"))
                .andExpect(jsonPath("$.content[1].lastName").value("Sharma"));
    }
    @Test
    void createEmployee_withInvalidData_shouldReturn400BadRequest() throws Exception {

        mockMvc.perform(post("/api/employee/create")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                    {
                        "firstName": "",
                        "lastName": "Saini",
                        "email": "invalid-email"
                    }
                    """))
                .andExpect(status().isBadRequest());

        verify(employeeService, never()).createEmployee(any(EmployeeDto.class));
    }
    @Test
    void getAllEmployees_shouldUseDefaultPagination() throws Exception {

        Pageable pageable = PageRequest.of(
                0, 5, Sort.by("firstName").ascending()
        );

        Page<EmployeeDto> employeePage = new PageImpl<>(
                List.of(
                        new EmployeeDto(1L, "Udmi", "Saini", "udmi@gmail.com")
                ),
                pageable,
                1
        );

        when(employeeService.getAllEmployees(0, 5, "firstName", "asc"))
                .thenReturn(employeePage);

        mockMvc.perform(get("/api/employee/get"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content.length()").value(1))
                .andExpect(jsonPath("$.content[0].firstName").value("Udmi"));

        verify(employeeService).getAllEmployees(0, 5, "firstName", "asc");
    }
    @Test
    void searchEmployees_shouldUseDefaultPagination() throws Exception {

        Pageable pageable = PageRequest.of(
                0, 5, Sort.by("firstName").ascending()
        );

        Page<EmployeeDto> employeePage = new PageImpl<>(
                List.of(
                        new EmployeeDto(1L, "Udmi", "Saini", "udmi@gmail.com")
                ),
                pageable,
                1
        );

        when(employeeService.searchEmployees(
                "Udmi", 0, 5, "firstName", "asc"
        )).thenReturn(employeePage);

        mockMvc.perform(get("/api/employee/search")
                        .param("keyword", "Udmi"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content.length()").value(1))
                .andExpect(jsonPath("$.content[0].firstName").value("Udmi"));

        verify(employeeService).searchEmployees(
                "Udmi", 0, 5, "firstName", "asc"
        );
    }
}