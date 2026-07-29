package com.example.employee_management_system.service;

import com.example.employee_management_system.dtos.DepartmentRequestDto;
import com.example.employee_management_system.dtos.DepartmentResponseDto;
import com.example.employee_management_system.entity.DepartmentEntity;
import com.example.employee_management_system.repository.DepartmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DepartmentService {
    @Autowired
    private DepartmentRepository departmentRepository;

    public DepartmentResponseDto saveDepartment(DepartmentRequestDto requestDto) {
        DepartmentEntity entity = new DepartmentEntity();
        entity.setDepartment(requestDto.getDepartment());
        DepartmentEntity savedEntity = departmentRepository.save(entity);
        DepartmentResponseDto dto = new DepartmentResponseDto();
        dto.setId(savedEntity.getId());
        dto.setDepartment(savedEntity.getDepartment());
        return dto;
    }

    public List<DepartmentResponseDto> getAllDepartment() {
        List<DepartmentEntity> entity = departmentRepository.findAll();
        return entity.stream().map(entity1 -> {
            DepartmentResponseDto dto = new DepartmentResponseDto();
            dto.setId(entity1.getId());
            dto.setDepartment(entity1.getDepartment());
            return dto;
        }).toList();
    }

    public void deleteById(Long id) {
        DepartmentEntity entity = departmentRepository.findById(id).
                orElseThrow(()->new RuntimeException("Department not found"));
        departmentRepository.delete(entity);
    }

    public DepartmentResponseDto getById(Long id) {
        DepartmentEntity entity = departmentRepository.findById(id).
                orElseThrow(()->new RuntimeException("Department not found"));
         DepartmentResponseDto dto = new DepartmentResponseDto();
         dto.setId(entity.getId());
         dto.setDepartment(entity.getDepartment());
         return dto;
    }

}
