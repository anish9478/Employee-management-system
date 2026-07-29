package com.example.employee_management_system.service;

import com.example.employee_management_system.dtos.EmployeeResponseDto;
import com.example.employee_management_system.entity.DepartmentEntity;
import com.example.employee_management_system.entity.EmployeeEntity;
import com.example.employee_management_system.repository.EmployeeRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.MockitoJUnitRunner;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class EmployeeServiceTest {
    @Mock
    private EmployeeRepository employeeRepository;
    @InjectMocks
    private EmployeeService employeeService;

    @Test
    void testEmployee(){
        DepartmentEntity department = new DepartmentEntity();
        department.setId(1L);
        department.setDepartment("IT");

        EmployeeEntity employee = new EmployeeEntity();
        employee.setId(1L);
        employee.setFirstName("Anish");
        employee.setLastName("Keshri");
        employee.setEmail("keshrianish123@gmail.com");
        employee.setAge(22);
        employee.setDesignation("Software engineer");
        employee.setSalary(80000.0);
        employee.setJoiningDate(LocalDate.now());
        employee.setDepartment(department);

        when(employeeRepository.findById(1L)).thenReturn(Optional.of(employee));

        EmployeeResponseDto dto = employeeService.getEmployeeById(1L);
        assertNotNull(dto);
        assertEquals(1L, dto.getId());
        assertEquals("Anish", dto.getFirstName());
        assertEquals("Keshri", dto.getLastName());
        assertEquals("keshrianish123@gmail.com", dto.getEmail());
        assertEquals(22, dto.getAge());
        assertEquals("Software engineer", dto.getDesignation());
        assertEquals(80000.0, dto.getSalary());
        assertEquals("IT",dto.getDepartmentName());



    }
    @Test
    void testEmp(){
        when(employeeRepository.findById(1L)).thenReturn(Optional.empty());

        RuntimeException exception = assertThrows(RuntimeException.class,()->employeeService.getEmployeeById(1L));
        assertEquals("employee not found!",exception.getMessage());
    }
}
