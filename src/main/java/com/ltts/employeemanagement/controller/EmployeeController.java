package com.ltts.employeemanagement.controller; // This class belongs to controller package

import com.ltts.employeemanagement.dto.EmployeeRequestDto; // This imports request DTO
import com.ltts.employeemanagement.dto.EmployeeResponseDto; // This imports response DTO
import com.ltts.employeemanagement.response.ApiResponse; // This imports common API response wrapper
import com.ltts.employeemanagement.service.EmployeeService; // This imports employee service
import jakarta.validation.Valid; // This enables validation on request body
import lombok.RequiredArgsConstructor; // This creates constructor for final fields
import org.springframework.http.HttpStatus; // This provides HTTP status codes
import org.springframework.http.ResponseEntity; // This returns response body with status code
import org.springframework.web.bind.annotation.*; // This imports REST annotations
import com.ltts.employeemanagement.response.PagedResponse; // This imports paged response
import java.util.List; // This imports List

@RequiredArgsConstructor // Lombok creates constructor for final employeeService field
@RestController // This tells Spring Boot this class handles REST APIs
@RequestMapping("/api/employees") // This is base URL for employee APIs
public class EmployeeController { // This controller handles employee APIs

    private final EmployeeService employeeService; // Spring injects EmployeeService here

    @PostMapping // This handles POST /api/employees
    public ResponseEntity<ApiResponse<EmployeeResponseDto>> createEmployee(@Valid @RequestBody EmployeeRequestDto employeeRequestDto) { // This creates employee

        EmployeeResponseDto createdEmployee = employeeService.createEmployee(employeeRequestDto); // Call service to create employee

        ApiResponse<EmployeeResponseDto> response = new ApiResponse<>(true, "Employee created successfully", createdEmployee); // Create common response

        return new ResponseEntity<>(response, HttpStatus.CREATED); // Return 201 Created
    }

    @GetMapping // This handles GET /api/employees
    public ResponseEntity<ApiResponse<List<EmployeeResponseDto>>> getAllEmployees() { // This gets all employees

        List<EmployeeResponseDto> employees = employeeService.getAllEmployees(); // Call service to fetch employees

        ApiResponse<List<EmployeeResponseDto>> response = new ApiResponse<>(true, "Employees fetched successfully", employees); // Create common response

        return ResponseEntity.ok(response); // Return 200 OK
    }

    @GetMapping("/{id}") // This handles GET /api/employees/{id}
    public ResponseEntity<ApiResponse<EmployeeResponseDto>> getEmployeeById(@PathVariable Long id) { // This gets employee by id

        EmployeeResponseDto employee = employeeService.getEmployeeById(id); // Call service to fetch employee

        ApiResponse<EmployeeResponseDto> response = new ApiResponse<>(true, "Employee fetched successfully", employee); // Create common response

        return ResponseEntity.ok(response); // Return 200 OK
    }

    @GetMapping("/email/{email}") // This handles GET /api/employees/email/{email}
    public ResponseEntity<ApiResponse<EmployeeResponseDto>> getEmployeeByEmail(@PathVariable String email) { // This gets employee by email

        EmployeeResponseDto employee = employeeService.getEmployeeByEmail(email); // Call service to fetch employee by email

        ApiResponse<EmployeeResponseDto> response = new ApiResponse<>(true, "Employee fetched successfully", employee); // Create common response

        return ResponseEntity.ok(response); // Return 200 OK
    }

    @PutMapping("/{id}") // This handles PUT /api/employees/{id}
    public ResponseEntity<ApiResponse<EmployeeResponseDto>> updateEmployee(@PathVariable Long id, @Valid @RequestBody EmployeeRequestDto employeeRequestDto) { // This updates employee

        EmployeeResponseDto updatedEmployee = employeeService.updateEmployee(id, employeeRequestDto); // Call service to update employee

        ApiResponse<EmployeeResponseDto> response = new ApiResponse<>(true, "Employee updated successfully", updatedEmployee); // Create common response

        return ResponseEntity.ok(response); // Return 200 OK
    }

    @DeleteMapping("/{id}") // This handles DELETE /api/employees/{id}
    public ResponseEntity<ApiResponse<Void>> deleteEmployee(@PathVariable Long id) { // This deletes employee

        employeeService.deleteEmployee(id); // Call service to delete employee

        ApiResponse<Void> response = new ApiResponse<>(true, "Employee deleted successfully", null); // Create common response with null data

        return ResponseEntity.ok(response); // Return 200 OK with message
    }
    @GetMapping("/paged") // This handles GET /api/employees/paged
    public ResponseEntity<ApiResponse<PagedResponse<EmployeeResponseDto>>> getAllEmployeesWithPagination(
            @RequestParam(defaultValue = "0") int page, // Read page number from query param, default 0
            @RequestParam(defaultValue = "5") int size, // Read page size from query param, default 5
            @RequestParam(defaultValue = "id") String sortBy, // Read sort field, default id
            @RequestParam(defaultValue = "asc") String sortDir // Read sort direction, default asc
    ) { // This API returns paginated employees

        PagedResponse<EmployeeResponseDto> pagedEmployees =
                employeeService.getAllEmployeesWithPagination(page, size, sortBy, sortDir); // Call service method

        ApiResponse<PagedResponse<EmployeeResponseDto>> response =
                new ApiResponse<>(true, "Employees fetched successfully", pagedEmployees); // Wrap response

        return ResponseEntity.ok(response); // Return 200 OK
    }
    @GetMapping("/department/{department}") // This handles GET /api/employees/department/{department}
    public ResponseEntity<ApiResponse<List<EmployeeResponseDto>>> getEmployeesByDepartment(@PathVariable String department) { // Read department from URL

        List<EmployeeResponseDto> employees = employeeService.getEmployeesByDepartment(department); // Call service

        ApiResponse<List<EmployeeResponseDto>> response =
                new ApiResponse<>(true, "Employees fetched successfully", employees); // Wrap response

        return ResponseEntity.ok(response); // Return 200 OK
    }
    @GetMapping("/search") // This handles GET /api/employees/search?name=Amit
    public ResponseEntity<ApiResponse<List<EmployeeResponseDto>>> searchEmployeesByName(@RequestParam String name) { // Read name from query param

        List<EmployeeResponseDto> employees = employeeService.searchEmployeesByName(name); // Call service

        ApiResponse<List<EmployeeResponseDto>> response =
                new ApiResponse<>(true, "Employees fetched successfully", employees); // Wrap response

        return ResponseEntity.ok(response); // Return 200 OK
    }
    @GetMapping("/salary-greater-than/{salary}") // This handles GET /api/employees/salary-greater-than/{salary}
    public ResponseEntity<ApiResponse<List<EmployeeResponseDto>>> getEmployeesWithSalaryGreaterThan(@PathVariable Double salary) { // Read salary from URL

        List<EmployeeResponseDto> employees = employeeService.getEmployeesWithSalaryGreaterThan(salary); // Call service

        ApiResponse<List<EmployeeResponseDto>> response =
                new ApiResponse<>(true, "Employees fetched successfully", employees); // Wrap response

        return ResponseEntity.ok(response); // Return 200 OK
    }
    @GetMapping("/filter") // This handles GET /api/employees/filter?department=Backend&salary=50000
    public ResponseEntity<ApiResponse<List<EmployeeResponseDto>>> getEmployeesByDepartmentAndSalaryGreaterThan(
            @RequestParam String department, // Read department from query param
            @RequestParam Double salary // Read salary from query param
    ) {

        List<EmployeeResponseDto> employees =
                employeeService.getEmployeesByDepartmentAndSalaryGreaterThan(department, salary); // Call service

        ApiResponse<List<EmployeeResponseDto>> response =
                new ApiResponse<>(true, "Employees fetched successfully", employees); // Wrap response

        return ResponseEntity.ok(response); // Return 200 OK
    }
}