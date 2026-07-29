package com.example.employee_management_system.dtos;

import jakarta.validation.constraints.NotBlank;

public class DepartmentRequestDto {
    @NotBlank(message = "department should not be empty")
    private String department;

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }
}
