package com.ltts.employeemanagement.service; // This class belongs to service package

import com.ltts.employeemanagement.dto.EmployeeRequestDto; // This imports request DTO
import com.ltts.employeemanagement.dto.EmployeeResponseDto; // This imports response DTO
import com.ltts.employeemanagement.entity.Employee; // This imports Employee entity
import com.ltts.employeemanagement.exception.DuplicateEmployeeException; // This imports duplicate employee exception
import com.ltts.employeemanagement.exception.EmployeeNotFoundException; // This imports employee not found exception
import com.ltts.employeemanagement.kafka.EmployeeEventProducer; // This imports Kafka producer class
import com.ltts.employeemanagement.repository.EmployeeRepository; // This imports employee repository
import com.ltts.employeemanagement.response.PagedResponse; // This imports paged response wrapper
import lombok.RequiredArgsConstructor; // This creates constructor for final fields
import org.springframework.data.domain.Page; // This stores paginated result
import org.springframework.data.domain.PageRequest; // This creates pagination request
import org.springframework.data.domain.Pageable; // This stores page information
import org.springframework.data.domain.Sort; // This handles sorting
import org.springframework.stereotype.Service; // This marks this class as service
import org.springframework.transaction.annotation.Transactional; // This manages database transactions

import java.util.List; // This imports List

@RequiredArgsConstructor // Lombok creates constructor for final fields
@Service // Spring Boot will manage this class as service bean
public class EmployeeService { // This class contains employee business logic

    private final EmployeeRepository employeeRepository; // This stores repository object

    private final EmployeeEventProducer employeeEventProducer; // This stores Kafka producer object

    @Transactional // If any runtime error happens, database changes will
    public EmployeeResponseDto createEmployee(EmployeeRequestDto employeeRequestDto) { // This method creates employee

        if (employeeRepository.existsByEmailAndDeletedFalse(employeeRequestDto.getEmail())) { // Check active employee with same email
            throw new DuplicateEmployeeException("Employee already exists with email: " + employeeRequestDto.getEmail()); // Throw duplicate email error
        }

        Employee employee = mapToEntity(employeeRequestDto); // Convert request DTO to entity

        Employee savedEmployee = employeeRepository.save(employee); // Save employee in database

        String eventMessage = "EMPLOYEE_CREATED: id=" + savedEmployee.getId()
                + ", name=" + savedEmployee.getName()
                + ", email=" + savedEmployee.getEmail()
                + ", department=" + savedEmployee.getDepartment(); // Create Kafka event message

        employeeEventProducer.sendEmployeeEvent(eventMessage); // Publish event to Kafka topic

        return mapToResponseDto(savedEmployee); // Return saved employee response
    }

    @Transactional(readOnly = true) // This method only reads data
    public List<EmployeeResponseDto> getAllEmployees() { // This method returns all active employees

        List<Employee> employees = employeeRepository.findByDeletedFalse(); // Fetch only active employees

        return employees.stream() // Convert list to stream
                .map(this::mapToResponseDto) // Convert each Employee entity to EmployeeResponseDto
                .toList(); // Convert stream back to list
    }

    @Transactional(readOnly = true) // This method only reads data
    public EmployeeResponseDto getEmployeeById(Long id) { // This method gets active employee by id

        Employee employee = employeeRepository.findByIdAndDeletedFalse(id) // Find active employee by id
                .orElseThrow(() -> new EmployeeNotFoundException("Employee not found with id: " + id)); // Throw 404 if not found

        return mapToResponseDto(employee); // Convert entity to response DTO
    }

    @Transactional(readOnly = true) // This method only reads data
    public EmployeeResponseDto getEmployeeByEmail(String email) { // This method gets active employee by email

        Employee employee = employeeRepository.findByEmailAndDeletedFalse(email) // Find active employee by email
                .orElseThrow(() -> new EmployeeNotFoundException("Employee not found with email: " + email)); // Throw 404 if not found

        return mapToResponseDto(employee); // Convert entity to response DTO
    }

    @Transactional // This makes update operation atomic
    public EmployeeResponseDto updateEmployee(Long id, EmployeeRequestDto employeeRequestDto) { // This method updates employee

        Employee existingEmployee = employeeRepository.findByIdAndDeletedFalse(id) // Find active employee by id
                .orElseThrow(() -> new EmployeeNotFoundException("Employee not found with id: " + id)); // Throw error if not found

        employeeRepository.findByEmailAndDeletedFalse(employeeRequestDto.getEmail()) // Check active employee with same email
                .ifPresent(employeeWithSameEmail -> { // If employee with same email exists

                    if (!employeeWithSameEmail.getId().equals(id)) { // If email belongs to another employee
                        throw new DuplicateEmployeeException("Employee already exists with email: " + employeeRequestDto.getEmail()); // Throw duplicate error
                    }
                });

        existingEmployee.setName(employeeRequestDto.getName()); // Update name
        existingEmployee.setEmail(employeeRequestDto.getEmail()); // Update email
        existingEmployee.setDepartment(employeeRequestDto.getDepartment()); // Update department
        existingEmployee.setSalary(employeeRequestDto.getSalary()); // Update salary

        Employee updatedEmployee = employeeRepository.save(existingEmployee); // Save updated employee

        return mapToResponseDto(updatedEmployee); // Return updated employee response
    }

    @Transactional // This makes soft delete atomic
    public void deleteEmployee(Long id) { // This method soft deletes employee

        Employee existingEmployee = employeeRepository.findByIdAndDeletedFalse(id) // Find active employee by id
                .orElseThrow(() -> new EmployeeNotFoundException("Employee not found with id: " + id)); // Throw error if not found

        existingEmployee.setDeleted(true); // Mark employee as deleted

        employeeRepository.save(existingEmployee); // Save deleted status in database
    }

    @Transactional(readOnly = true) // This method only reads data
    public PagedResponse<EmployeeResponseDto> getAllEmployeesWithPagination(
            int page,
            int size,
            String sortBy,
            String sortDir
    ) { // This method returns employees with pagination and sorting

        Sort sort = sortDir.equalsIgnoreCase("desc") // Check if sorting direction is descending
                ? Sort.by(sortBy).descending() // If desc, sort in descending order
                : Sort.by(sortBy).ascending(); // Otherwise sort in ascending order

        Pageable pageable = PageRequest.of(page, size, sort); // Create pagination request with page, size, and sorting

        Page<Employee> employeePage = employeeRepository.findByDeletedFalse(pageable); // Fetch active employees page from database

        List<EmployeeResponseDto> employeeResponseDtoList = employeePage.getContent() // Get actual employee list from page
                .stream() // Convert list to stream
                .map(this::mapToResponseDto) // Convert each Employee entity to EmployeeResponseDto
                .toList(); // Convert stream back to list

        return new PagedResponse<>( // Create paged response object
                employeeResponseDtoList, // Actual employee list
                employeePage.getNumber(), // Current page number
                employeePage.getSize(), // Page size
                employeePage.getTotalElements(), // Total active employees count
                employeePage.getTotalPages(), // Total pages
                employeePage.isLast() // Whether current page is last
        );
    }

    @Transactional(readOnly = true) // This method only reads data
    public List<EmployeeResponseDto> getEmployeesByDepartment(String department) { // This method gets active employees by department

        List<Employee> employees = employeeRepository.findByDepartmentAndDeletedFalse(department); // Fetch employees by department

        return employees.stream() // Convert list to stream
                .map(this::mapToResponseDto) // Convert each entity to response DTO
                .toList(); // Convert stream back to list
    }

    @Transactional(readOnly = true) // This method only reads data
    public List<EmployeeResponseDto> searchEmployeesByName(String name) { // This method searches active employees by name

        List<Employee> employees = employeeRepository.findByNameContainingIgnoreCaseAndDeletedFalse(name); // Search employee by name ignoring case

        return employees.stream() // Convert list to stream
                .map(this::mapToResponseDto) // Convert each entity to response DTO
                .toList(); // Convert stream back to list
    }

    @Transactional(readOnly = true) // This method only reads data
    public List<EmployeeResponseDto> getEmployeesWithSalaryGreaterThan(Double salary) { // This method gets employees with salary greater than given value

        List<Employee> employees = employeeRepository.findBySalaryGreaterThanAndDeletedFalse(salary); // Fetch employees with salary greater than value

        return employees.stream() // Convert list to stream
                .map(this::mapToResponseDto) // Convert each entity to response DTO
                .toList(); // Convert stream back to list
    }

    @Transactional(readOnly = true) // This method only reads data
    public List<EmployeeResponseDto> getEmployeesByDepartmentAndSalaryGreaterThan(String department, Double salary) { // This method gets active employees by department and salary

        List<Employee> employees = employeeRepository.findActiveEmployeesByDepartmentAndSalaryGreaterThan(department, salary); // Call custom JPQL query

        return employees.stream() // Convert list to stream
                .map(this::mapToResponseDto) // Convert each Employee entity to EmployeeResponseDto
                .toList(); // Convert stream back to list
    }

    private Employee mapToEntity(EmployeeRequestDto employeeRequestDto) { // This method converts request DTO to entity

        Employee employee = new Employee(); // Create employee entity object

        employee.setName(employeeRequestDto.getName()); // Set name
        employee.setEmail(employeeRequestDto.getEmail()); // Set email
        employee.setDepartment(employeeRequestDto.getDepartment()); // Set department
        employee.setSalary(employeeRequestDto.getSalary()); // Set salary

        return employee; // Return employee entity
    }

    private EmployeeResponseDto mapToResponseDto(Employee employee) { // This method converts entity to response DTO

        EmployeeResponseDto employeeResponseDto = new EmployeeResponseDto(); // Create response DTO object

        employeeResponseDto.setId(employee.getId()); // Set id
        employeeResponseDto.setName(employee.getName()); // Set name
        employeeResponseDto.setEmail(employee.getEmail()); // Set email
        employeeResponseDto.setDepartment(employee.getDepartment()); // Set department
        employeeResponseDto.setSalary(employee.getSalary()); // Set salary
        employeeResponseDto.setDeleted(employee.isDeleted()); // Set deleted flag
        employeeResponseDto.setCreatedAt(employee.getCreatedAt()); // Set createdAt
        employeeResponseDto.setUpdatedAt(employee.getUpdatedAt()); // Set updatedAt

        return employeeResponseDto; // Return response DTO
    }
}