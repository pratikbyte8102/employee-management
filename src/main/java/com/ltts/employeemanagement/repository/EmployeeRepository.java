package com.ltts.employeemanagement.repository; // This interface belongs to repository package

import com.ltts.employeemanagement.entity.Employee; // This imports Employee entity
import org.springframework.data.domain.Page; // This represents paginated result
import org.springframework.data.domain.Pageable; // This contains page number, size, and sorting
import org.springframework.data.jpa.repository.JpaRepository; // This gives ready-made CRUD methods
import org.springframework.data.jpa.repository.Query; // This is used to write custom JPQL query
import org.springframework.data.repository.query.Param; // This is used to pass method parameter into query
import java.util.List; // This is used to return list of employees
import java.util.Optional; // This is used because employee may or may not exist

public interface EmployeeRepository extends JpaRepository<Employee, Long> { // Employee is entity, Long is primary key type

    Optional<Employee> findByEmailAndDeletedFalse(String email); // Find active employee by email

    boolean existsByEmailAndDeletedFalse(String email); // Check active employee exists by email

    Optional<Employee> findByIdAndDeletedFalse(Long id); // Find active employee by id

    List<Employee> findByDeletedFalse(); // Find all active employees

    Page<Employee> findByDeletedFalse(Pageable pageable); // Find active employees with pagination and sorting
    List<Employee> findByDepartmentAndDeletedFalse(String department); // Find active employees by department

    List<Employee> findByNameContainingIgnoreCaseAndDeletedFalse(String name); // Search active employees by name

    List<Employee> findBySalaryGreaterThanAndDeletedFalse(Double salary); // Find active employees with salary greater than given salary
    @Query("SELECT e FROM Employee e WHERE e.department = :department AND e.salary > :salary AND e.deleted = false")
    List<Employee> findActiveEmployeesByDepartmentAndSalaryGreaterThan(
            @Param("department") String department,
            @Param("salary") Double salary
    );
}