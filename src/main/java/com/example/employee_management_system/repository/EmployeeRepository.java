package com.example.employee_management_system.repository;

import com.example.employee_management_system.entity.EmployeeEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;


import java.util.List;
import java.util.Optional;

public interface EmployeeRepository extends JpaRepository<EmployeeEntity, Long> {
    public Optional<EmployeeEntity> findByEmail(String email);
    public List<EmployeeEntity> findByFirstName(String firstName);
    public List<EmployeeEntity> findByLastName(String lastName);
    public List<EmployeeEntity> findBySalaryGreaterThan(Double salary);
    @Query("""
            Select e from EmployeeEntity e where e.salary > :salary
            """)
    public List<EmployeeEntity> findEmployeesWhereSalaryGreaterThan(@Param("salary") Double salary);
    @Query("""
            Select e from EmployeeEntity e where e.salary BETWEEN :minSalary And :maxSalary
            """)
    public List<EmployeeEntity> findSalaryBetween(@Param("minSalary") Double minSalary, @Param("maxSalary") Double maxSalary);

    public List<EmployeeEntity> findByFirstNameContainingIgnoreCase(String firstName);

    public List<EmployeeEntity> findByDepartment_DepartmentContainingIgnoreCase(String department);

    long count();
    @Query(" Select AVG(e.salary) from EmployeeEntity  e ")
    Double findAverageSalary();
    @Query("Select MIN(e.salary) from EmployeeEntity e")
    Double findLowestSalary();
    @Query("Select MAX(e.salary) from EmployeeEntity e")
    Double findHighestSalary();

    @Query("""
            Select e.department.department,count(e) from EmployeeEntity e Group by e.department.department
            """)
    List<Object[]> countEmployeesByDepartment();

}
