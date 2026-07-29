package com.example.employee_management_system.exception;

public class EmployeeNotfoundException extends RuntimeException {
    public EmployeeNotfoundException(String message) {
        super(message);
    }
}
