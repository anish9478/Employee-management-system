package com.example.employee_management_system.service;

import com.example.employee_management_system.dtos.DashboardResponseDto;
import com.example.employee_management_system.repository.DepartmentRepository;
import com.example.employee_management_system.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class DashboardService {
    @Autowired
    private EmployeeRepository employee;
    @Autowired
    private DepartmentRepository department;

    public DashboardResponseDto getDashboardStats() {
        DashboardResponseDto dto = new DashboardResponseDto();
        dto.setAverageSalary(employee.findAverageSalary());
        dto.setHighestSalary(employee.findHighestSalary());
        dto.setLowestSalary(employee.findLowestSalary());
        dto.setTotalEmployee(employee.count());
        dto.setTotalDepartment(department.count());

        Map<String,Long> map = new HashMap<>();
        List<Object[]> result = employee.countEmployeesByDepartment();
        for (Object[] row : result) {
            map.put((String)row[0], (Long)row[1]);
        }
        dto.setEmployeeDepartment(map);
        return dto;

    }
}
