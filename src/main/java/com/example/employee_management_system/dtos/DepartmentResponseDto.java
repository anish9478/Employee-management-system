package com.example.employee_management_system.dtos;

public class DepartmentResponseDto {
    private Long id;
    private String department;

    public Long getId() {

        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }
}
