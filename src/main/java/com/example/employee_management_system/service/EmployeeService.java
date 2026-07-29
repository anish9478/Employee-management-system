package com.example.employee_management_system.service;

import com.example.employee_management_system.dtos.EmployeeRequestDto;
import com.example.employee_management_system.dtos.EmployeeResponseDto;
import com.example.employee_management_system.entity.DepartmentEntity;
import com.example.employee_management_system.entity.EmployeeEntity;
import com.example.employee_management_system.repository.DepartmentRepository;
import com.example.employee_management_system.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.mail.MailSender;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;


import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.List;
import java.util.UUID;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;
    @Autowired
    private DepartmentRepository departmentRepository;
    @Autowired
    private MailService mailService;
    @Value("${file.upload-dir}")
    private String uploadDir;

    public String uploadProfilePhoto(Long id, MultipartFile file) throws IOException {
        EmployeeEntity employee = employeeRepository.findById(id).
                orElseThrow(()-> new RuntimeException("employee not found"));
        if(file.isEmpty()) {
            throw new RuntimeException("please enter a profile photo") ;
        }
        String fileName = UUID.randomUUID() + "_"+ file.getOriginalFilename();
        Path uploadPath = Paths.get(uploadDir);
        System.out.println(uploadPath.toAbsolutePath());
        if(!Files.exists(uploadPath)) {
            Files.createDirectories(uploadPath);
        }
        Path filePath = uploadPath.resolve(fileName);
        try{
            Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);
            System.out.println("Step 4");
        } catch (IOException e) {
            e.printStackTrace();
            throw e;
        }
        employee.setProfileImage(fileName);
        employeeRepository.save(employee);
        return "photo uploaded successfully";
    }

    public ResponseEntity<Resource> getProfilePhoto(Long id)throws IOException{
        EmployeeEntity employee = employeeRepository.findById(id)
                .orElseThrow(()->new RuntimeException("Employee not found"));
        Path filePath =  Paths.get(uploadDir).resolve(employee.getProfileImage());
        org.springframework.core.io.Resource resource = new UrlResource(filePath.toUri());
        if(!resource.exists()){
            throw new IOException("image not found");

        }
        System.out.println("Image displayed successfully");
        return ResponseEntity.ok()
                .contentType(MediaType.IMAGE_JPEG)
                .body(resource);
    }



    public EmployeeResponseDto saveEmployee(EmployeeRequestDto requestDto) {
        EmployeeEntity employee = new EmployeeEntity();

        employee.setFirstName(requestDto.getFirstName());
        employee.setLastName(requestDto.getLastName());
        employee.setEmail(requestDto.getEmail());
        employee.setAge(requestDto.getAge());
        employee.setDesignation(requestDto.getDesignation());
        employee.setSalary(requestDto.getSalary());
        employee.setJoiningDate(requestDto.getJoiningDate());
        DepartmentEntity department = departmentRepository.findById(requestDto.getDepartmentId()).
                orElseThrow(()->new RuntimeException("department not found"));
        employee.setDepartment(department);
        EmployeeEntity employeeEntity = employeeRepository.save(employee);
        try{
            mailService.sendWelcomeMail(
                    employeeEntity.getEmail(),
                    employeeEntity.getFirstName(),
                    employeeEntity.getDesignation(),
                    employeeEntity.getDepartment().getDepartment()


            );
        } catch (Exception e) {
            e.printStackTrace();
        }


        return mapFunc(employeeEntity);
    }

    public Page<EmployeeResponseDto> getAllEmployees(Pageable pageable) {
        Page<EmployeeEntity> employeeEntities = employeeRepository.findAll(pageable);
        return employeeEntities.map(this::mapFunc);
    }

    public void deleteById(Long id) {
        EmployeeEntity repository = employeeRepository.findById(id).
                orElseThrow(()-> new RuntimeException("Employee not found!"));
        employeeRepository.delete(repository);
    }

    public EmployeeResponseDto getEmployeeById(Long id) {
        EmployeeEntity employee = employeeRepository.findById(id).
                orElseThrow(()->new RuntimeException("employee not found!"));
        return mapFunc(employee);
    }

    public EmployeeResponseDto updateById(Long id, EmployeeRequestDto updatedEmployee) {
        EmployeeEntity employee = employeeRepository.findById(id).
                orElseThrow(()->new RuntimeException("employee not found"));

        employee.setFirstName(updatedEmployee.getFirstName());
        employee.setLastName(updatedEmployee.getLastName());
        employee.setEmail(updatedEmployee.getEmail());
        employee.setAge(updatedEmployee.getAge());
        employee.setDesignation(updatedEmployee.getDesignation());
        employee.setSalary(updatedEmployee.getSalary());
        employee.setJoiningDate(updatedEmployee.getJoiningDate());

        EmployeeEntity entity = employeeRepository.save(employee);
        return mapFunc(entity);
    }

    public EmployeeResponseDto findByEmail(String email) {
        EmployeeEntity entity = employeeRepository.findByEmail(email).
                orElseThrow(()->new RuntimeException("email not found"));
        return mapFunc(entity);
    }

    public List<EmployeeResponseDto> findByFirstName(String firstName) {
        List<EmployeeEntity> entity = employeeRepository.findByFirstName(firstName);
        if(entity.isEmpty()){
            throw new RuntimeException("name not found");
        }

        return entity.stream().map(this::mapFunc).toList();
    }

    public List<EmployeeResponseDto> findUsingLastName(String lastName) {
        List<EmployeeEntity> entity = employeeRepository.findByLastName(lastName);
        if(entity.isEmpty()) {
            throw new RuntimeException("lastName not found");
        }
        return entity.stream().map(this::mapFunc).toList();
    }

    public List<EmployeeResponseDto> findBySalaryGreaterThan(Double salary) {
        List<EmployeeEntity> entity = employeeRepository.findBySalaryGreaterThan(salary);
        if (entity.isEmpty()) {
            throw new RuntimeException("employees found with a salary "+salary);
        }
        return entity.stream().map(this::mapFunc).toList();
    }

    public List<EmployeeResponseDto> findEmployeeSalaryGreaterThan(Double salary) {
        List<EmployeeEntity> entities = employeeRepository.findEmployeesWhereSalaryGreaterThan(salary);
        if(entities.isEmpty()) {
            throw new RuntimeException("employee not found");
        }
        return entities.stream().map(this::mapFunc).toList();
    }

    public List<EmployeeResponseDto> findBySalary(Double minSalary, Double maxSalary) {
        List<EmployeeEntity> entities = employeeRepository.findSalaryBetween(minSalary, maxSalary);
        if(minSalary.isNaN() && maxSalary.isNaN()) {
            throw new RuntimeException("employees cannot be found check salary");
        }
        return entities.stream().map(this::mapFunc).toList();
    }

    private EmployeeResponseDto mapFunc(EmployeeEntity entity){
        EmployeeResponseDto dto = new EmployeeResponseDto();
        dto.setId(entity.getId());
        dto.setFirstName(entity.getFirstName());
        dto.setLastName(entity.getLastName());
        dto.setAge(entity.getAge());
        dto.setEmail(entity.getEmail());
        dto.setDesignation(entity.getDesignation());
        dto.setSalary(entity.getSalary());
        dto.setJoiningDate(entity.getJoiningDate());
        dto.setProfileImage(entity.getProfileImage());
        if(entity.getProfileImage()!=null){
            dto.setProfileImageUrl("http://localhost:8083/images/"+entity.getProfileImage());
        }
        if(entity.getDepartment()!=null){
            dto.setDepartmentId(entity.getDepartment().getId());
            dto.setDepartmentName(entity.getDepartment().getDepartment());
        }
        return dto;
    }

    public List<EmployeeResponseDto> searchEmployees(String firstName) {
        List<EmployeeEntity> entities = employeeRepository.findByFirstNameContainingIgnoreCase(firstName);
        if (entities.isEmpty()) {
            throw new RuntimeException("employee using this firstName not  found");
        }
        return entities.stream().map(this::mapFunc).toList();
    }


    public List<EmployeeResponseDto> searchUsingDepartment(String department) {
        List<EmployeeEntity> entities = employeeRepository.findByDepartment_DepartmentContainingIgnoreCase(department);
        if (entities.isEmpty()) {
            throw new RuntimeException("No employee added with this department");
        }
        return entities.stream().map(this::mapFunc).toList();
    }
}
