package com.example.employee_management_system.exception;

import com.example.employee_management_system.dtos.ErrorResponseDto;
import com.example.employee_management_system.dtos.ValidationErrorResponseDto;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(EmployeeNotfoundException.class)
    public ResponseEntity<ErrorResponseDto> handleException(EmployeeNotfoundException exe,
                                                            HttpServletRequest request) {
        ErrorResponseDto errorResponseDto = new ErrorResponseDto();
        errorResponseDto.setTimestamp(LocalDateTime.now());
        errorResponseDto.setMessage(exe.getMessage());
        errorResponseDto.setPath(request.getRequestURI());
        errorResponseDto.setStatus(HttpStatus.NOT_FOUND.value());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponseDto);
    }
    @ExceptionHandler(DepartmentNotFoundException.class)
    public ResponseEntity<ErrorResponseDto> handleExceptionDepartment(DepartmentNotFoundException dept,
                                                                      HttpServletRequest request) {
        ErrorResponseDto dto = new ErrorResponseDto();
        dto.setTimestamp(LocalDateTime.now());
        dto.setStatus(HttpStatus.NOT_FOUND.value());
        dto.setPath(request.getRequestURI());
        dto.setMessage(dept.getMessage());

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(dto);
    }
    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<ErrorResponseDto> handleRuntimeException(RuntimeException re , HttpServletRequest request) {
        ErrorResponseDto dto = new ErrorResponseDto();
        dto.setTimestamp(LocalDateTime.now());
        dto.setStatus(HttpStatus.BAD_REQUEST.value());
        dto.setPath(request.getRequestURI());
        dto.setMessage(re.getMessage());

        return ResponseEntity.badRequest().body(dto);
    }


    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponseDto> handleException(Exception ex, HttpServletRequest request) {
        ErrorResponseDto dto = new ErrorResponseDto();
        dto.setPath(request.getRequestURI());
        dto.setTimestamp(LocalDateTime.now());
        dto.setStatus(HttpStatus.INTERNAL_SERVER_ERROR.value());
        dto.setMessage("Something went wrong");

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(dto);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ValidationErrorResponseDto> handleException(MethodArgumentNotValidException ex, HttpServletRequest request){
        Map<String, String> errors = new HashMap<>();
        ex.getBindingResult().getFieldErrors().forEach(error->{
            errors.put(error.getField(), error.getDefaultMessage());
        });
        ValidationErrorResponseDto dto = new ValidationErrorResponseDto();
        dto.setTimestamp(LocalDateTime.now());
        dto.setMessage("Validation failed");
        dto.setPath(request.getRequestURI());
        dto.setError(errors);
        dto.setStatus(HttpStatus.BAD_REQUEST.value());

        return ResponseEntity.badRequest().body(dto);
    }


}
