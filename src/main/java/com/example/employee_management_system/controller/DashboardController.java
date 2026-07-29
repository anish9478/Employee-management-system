package com.example.employee_management_system.controller;

import com.example.employee_management_system.dtos.DashboardResponseDto;
import com.example.employee_management_system.service.DashboardService;
import com.example.employee_management_system.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/dashboard")
public class DashboardController {
    @Autowired
    private DashboardService dashboardService;
    @GetMapping("/stats")
    public ResponseEntity<DashboardResponseDto> createDashboard(){
        DashboardResponseDto dashboardResponseDto = dashboardService.getDashboardStats();
        return ResponseEntity.ok(dashboardResponseDto);
    }

}
