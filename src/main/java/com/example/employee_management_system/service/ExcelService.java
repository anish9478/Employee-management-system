package com.example.employee_management_system.service;

import com.example.employee_management_system.entity.EmployeeEntity;
import com.example.employee_management_system.repository.EmployeeRepository;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.List;

@Service
public class ExcelService {
    @Autowired
    private EmployeeRepository repository;

    public ByteArrayInputStream exportEmployees()throws IOException{
        Workbook workbook =  new XSSFWorkbook();
        Sheet sheet = workbook.createSheet("Employees");
        Row row = sheet.createRow(0);
        row.createCell(0).setCellValue("ID");
        row.createCell(1).setCellValue("FirstName");
        row.createCell(2).setCellValue("LastName");
        row.createCell(3).setCellValue("Email");
        row.createCell(4).setCellValue("Age");
        row.createCell(5).setCellValue("Department");
        row.createCell(6).setCellValue("Designation");
        row.createCell(7).setCellValue("Salary");

        List<EmployeeEntity> employees = repository.findAll();
        int rowNum = 1;
        for(EmployeeEntity employee: employees) {
            Row rowData = sheet.createRow(rowNum++);
            rowData.createCell(0).setCellValue(employee.getId());
            rowData.createCell(1).setCellValue(employee.getFirstName());
            rowData.createCell(2).setCellValue(employee.getLastName());
            rowData.createCell(3).setCellValue(employee.getEmail());
            rowData.createCell(4).setCellValue(employee.getAge());
            if (employee.getDepartment() != null) {
                rowData.createCell(5).setCellValue(employee.getDepartment().getDepartment());
            } else {
                rowData.createCell(5).setCellValue("");
            }
            rowData.createCell(6).setCellValue(employee.getDesignation());

        }
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        workbook.write(out);
        workbook.close();
        return new ByteArrayInputStream(out.toByteArray());
    }

}
