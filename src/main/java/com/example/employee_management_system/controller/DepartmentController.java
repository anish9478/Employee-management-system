package com.example.employee_management_system.controller;

import com.example.employee_management_system.dtos.DepartmentRequestDto;
import com.example.employee_management_system.dtos.DepartmentResponseDto;
import com.example.employee_management_system.service.DepartmentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/departments")
public class DepartmentController {
    @Autowired
    private DepartmentService departmentService;

    @PostMapping
    public DepartmentResponseDto saveDepartment(@Valid @RequestBody DepartmentRequestDto entity) {
        return departmentService.saveDepartment(entity);
    }

    @GetMapping
    public List<DepartmentResponseDto> getAllDepartment() {
        return departmentService.getAllDepartment();
    }

    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable Long id) {
        departmentService.deleteById(id);
    }

    @GetMapping("/{id}")
    public ResponseEntity<DepartmentResponseDto> findById(@PathVariable Long id) {
        DepartmentResponseDto dto = departmentService.getById(id);
        return ResponseEntity.ok(dto);
    }
}
