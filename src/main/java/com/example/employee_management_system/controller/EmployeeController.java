package com.example.employee_management_system.controller;

import com.example.employee_management_system.dtos.EmployeeRequestDto;
import com.example.employee_management_system.dtos.EmployeeResponseDto;
import com.example.employee_management_system.entity.EmployeeEntity;
import com.example.employee_management_system.service.EmployeeService;
import com.example.employee_management_system.service.ExcelService;
import com.example.employee_management_system.service.PdfService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.InputStreamResource;
import org.springframework.core.io.Resource;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Collections;
import java.util.List;

@RestController
@RequestMapping("/employees")
public class EmployeeController {
    @Autowired
    private EmployeeService employeeService;
    @Autowired
    private ExcelService excelService;
    @Autowired
    private PdfService pdfService;

    @Operation(summary = "Create Employee",
            description = "create a employee and save it in the database")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Employee created Successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid request data"),
            @ApiResponse(responseCode = "404", description = "Department not found")
    })
    @PostMapping
    public ResponseEntity<EmployeeResponseDto> saveEmployee(@Valid @RequestBody EmployeeRequestDto requestDto){
        EmployeeResponseDto dto = employeeService.saveEmployee(requestDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(dto);
    }

    @Operation(summary = "Get All the employees")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Employee found")
    })
    @GetMapping
    public ResponseEntity<Page<EmployeeResponseDto>> getAllEntries(@ParameterObject Pageable pageable) {
        Page<EmployeeResponseDto> dto= employeeService.getAllEmployees(pageable);
        return ResponseEntity.ok(dto);

    }
    @Operation(summary = "Delete employee by id")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Employee deleted")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable Long id) {
         employeeService.deleteById(id);
         return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
    @Operation(summary = "Get employee by id")
    @ApiResponses({
            @ApiResponse(responseCode = "202", description = "employee found"),
            @ApiResponse(responseCode = "404", description = "employee not found")
    })
    @GetMapping("/{id}")
    public ResponseEntity<EmployeeResponseDto> getEmployeeById(@PathVariable Long id) {
        EmployeeResponseDto dto = employeeService.getEmployeeById(id);
        return ResponseEntity.ok(dto);
    }
    @Operation(summary = "Update employee by id")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Employee updated"),
            @ApiResponse(responseCode = "404", description = "Employee not updated")
    })
    @PutMapping("/{id}")
    public ResponseEntity<EmployeeResponseDto> updateById(@PathVariable Long id,@Valid@RequestBody EmployeeRequestDto entity) {
        EmployeeResponseDto dto = employeeService.updateById(id, entity);
        return ResponseEntity.ok(dto);
    }
    @Operation(summary = "get employee using email")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "employee found"),
            @ApiResponse(responseCode = "500", description = "employee not found")
    })
    @GetMapping("/email/{email}")
    public ResponseEntity<EmployeeResponseDto> findByEmail(@PathVariable String email) {
        EmployeeResponseDto entity  = employeeService.findByEmail(email);
        return ResponseEntity.ok(entity);
    }

    @GetMapping("/firstName/{firstName}")
    public ResponseEntity<EmployeeResponseDto> findByFirstName(@PathVariable String firstName) {
        List<EmployeeResponseDto> entity = employeeService.findByFirstName(firstName);
        return ResponseEntity.ok((EmployeeResponseDto) entity);
    }

    @GetMapping("/lastName/{lastName}")
    public ResponseEntity<EmployeeResponseDto> findByLastName(@PathVariable String lastName) {
        List<EmployeeResponseDto> dto = employeeService.findUsingLastName(lastName);
        return ResponseEntity.ok((EmployeeResponseDto) dto);
    }

    @GetMapping("/salary/{salary}")
    public ResponseEntity<List<EmployeeResponseDto>> findBySalaryGreaterThan(@PathVariable Double salary) {
        List<EmployeeResponseDto> dto = employeeService.findBySalaryGreaterThan(salary);
        return ResponseEntity.ok(dto);
    }

    @GetMapping("/sal/{salary}")
    public ResponseEntity<List<EmployeeResponseDto>> findSalaryGreaterThan(@PathVariable Double salary) {
        List<EmployeeResponseDto> dto = employeeService.findEmployeeSalaryGreaterThan(salary);
        return ResponseEntity.ok(dto);
    }

    @GetMapping("minSalary/maxSalary/{minSalary}/{maxSalary}")
    public ResponseEntity<List<EmployeeResponseDto>> findSalaryBetween(@PathVariable Double minSalary, @PathVariable Double maxSalary) {
        List<EmployeeResponseDto> dto = employeeService.findBySalary(minSalary, maxSalary);
        return ResponseEntity.ok(dto);
    }

    @PostMapping("/{id}/upload-photo")
    public ResponseEntity<String> uploadProfilePhoto(@PathVariable Long id, @RequestParam("photo")MultipartFile photo) throws IOException{
        String message = employeeService.uploadProfilePhoto(id, photo);
        return ResponseEntity.ok(message);
    }

    @GetMapping("/{id}/photo")
    public ResponseEntity<Resource> getProfilePhoto(@PathVariable Long id)throws IOException{
        return employeeService.getProfilePhoto(id);
    }

    @GetMapping("/search")
    public ResponseEntity<List<EmployeeResponseDto>> searchEmployees(@RequestParam String firstName){
        return ResponseEntity.ok(employeeService.searchEmployees(firstName));
    }

    @GetMapping("/department/search")
    public ResponseEntity<List<EmployeeResponseDto>> searchUsingDepartment(@RequestParam String department){
        return ResponseEntity.ok(employeeService.searchUsingDepartment(department));
    }

    @GetMapping("/excel/export")
    public ResponseEntity<InputStreamResource> exportExcel()throws IOException{
        ByteArrayInputStream excel = excelService.exportEmployees();
        HttpHeaders headers = new HttpHeaders();
        headers.add(HttpHeaders.CONTENT_DISPOSITION,"attachment; filename=employees.xlsx");

        return ResponseEntity.ok().headers(headers).contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(new InputStreamResource(excel));

    }

    @GetMapping("/pdf/export")
    public ResponseEntity<InputStreamResource> exportPdf()throws Exception{
        ByteArrayInputStream inputStream = pdfService.exportPdf();
        HttpHeaders headers = new HttpHeaders();
        headers.add(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename = employees.pdf");
        return ResponseEntity.ok().headers(headers).contentType(MediaType.APPLICATION_PDF)
                .body(new InputStreamResource(inputStream));
    }

}
