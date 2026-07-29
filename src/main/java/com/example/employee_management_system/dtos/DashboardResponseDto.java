package com.example.employee_management_system.dtos;

import java.util.List;
import java.util.Map;

public class DashboardResponseDto {
    private Long totalEmployee;
    private Long totalDepartment;
    private Double averageSalary;
    private Double lowestSalary;
    private Double highestSalary;

    public Long getTotalEmployee() {
        return totalEmployee;
    }

    public void setTotalEmployee(Long totalEmployee) {
        this.totalEmployee = totalEmployee;
    }

    public Long getTotalDepartment() {
        return totalDepartment;
    }

    public void setTotalDepartment(Long totalDepartment) {
        this.totalDepartment = totalDepartment;
    }

    public Double getAverageSalary() {
        return averageSalary;
    }

    public void setAverageSalary(Double averageSalary) {
        this.averageSalary = averageSalary;
    }

    public Double getLowestSalary() {
        return lowestSalary;
    }

    public void setLowestSalary(Double lowestSalary) {
        this.lowestSalary = lowestSalary;
    }

    public Double getHighestSalary() {
        return highestSalary;
    }

    public void setHighestSalary(Double highestSalary) {
        this.highestSalary = highestSalary;
    }

    private Map<String,Long> employeeDepartment;

    public Map<String, Long> getEmployeeDepartment() {
        return employeeDepartment;
    }

    public void setEmployeeDepartment(Map<String, Long> employeeDepartment) {
        this.employeeDepartment = employeeDepartment;
    }
}
