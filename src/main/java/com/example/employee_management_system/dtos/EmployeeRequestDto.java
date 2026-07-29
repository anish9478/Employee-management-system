package com.example.employee_management_system.dtos;

import jakarta.validation.constraints.*;

import java.time.LocalDate;

public class EmployeeRequestDto {
    @NotBlank(message = "name cannot be null")
    @Size(min = 2, max = 50, message = "Name must be between 2 and 50")
    private String firstName;
    @NotBlank(message = "lastName cannot be null")
    @Size(min = 2, max = 50, message = "Name must be between 2 and 50")
    private String lastName;
    @Email(message = "enter a valid email")
    @NotBlank(message = "email cannot be empty")
    private String email;
    @Min(value = 18, message = "Age msut be gt 18")
    private Integer age;
    @NotBlank(message = "please provide your designation")
    private String designation;
    @Positive(message = "salary must be gt 20000")
    private Double salary;
    @NotNull(message = "joining date is must")
    private LocalDate joiningDate;

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public String getDesignation() {
        return designation;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

    public Double getSalary() {
        return salary;
    }

    public void setSalary(Double salary) {
        this.salary = salary;
    }

    public LocalDate getJoiningDate() {
        return joiningDate;
    }

    public void setJoiningDate(LocalDate joiningDate) {
        this.joiningDate = joiningDate;
    }

    private Long departmentId;

    public Long getDepartmentId() {
        return departmentId;
    }

    public void setDepartmentId(Long departmentId) {
        this.departmentId = departmentId;
    }
    private String departmentName;

    public String getDepartmentName() {
        return departmentName;
    }

    public void setDepartmentName(String departmentName) {
        this.departmentName = departmentName;
    }
}
