package com.example.employee_management_system.service;

import com.example.employee_management_system.entity.EmployeeEntity;
import com.example.employee_management_system.repository.EmployeeRepository;
import com.lowagie.text.Document;
import com.lowagie.text.Paragraph;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.List;

@Service
public class PdfService {
    @Autowired
    private EmployeeRepository repository;
    public ByteArrayInputStream exportPdf()throws IOException{
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        Document document = new Document();
        PdfWriter.getInstance(document, out);
        document.open();
        document.add(new Paragraph("Employee Report"));
        document.add(new Paragraph(" "));
        PdfPTable table = new PdfPTable(7);
        table.addCell("ID");
        table.addCell("FirstName");
        table.addCell("LastName");
        table.addCell("Email");
        table.addCell("Department");
        table.addCell("Designation");
        table.addCell("Salary");

        List<EmployeeEntity> employees = repository.findAll();
        for (EmployeeEntity employee: employees){
            table.addCell(String.valueOf(employee.getId()));
            table.addCell(employee.getFirstName());
            table.addCell(employee.getLastName());
            table.addCell(employee.getEmail());
            if(employee.getDepartment() != null){
                table.addCell(employee.getDepartment().getDepartment());
            }
            table.addCell(employee.getDesignation());
            table.addCell(String.valueOf(employee.getSalary()));
        }
        document.add(table);
        document.close();
        return new ByteArrayInputStream(out.toByteArray());

    }
}
