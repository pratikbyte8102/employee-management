package com.ltts.employeemanagement.dto; // This class belongs to dto package

import jakarta.validation.constraints.Email; // This validates email format
import jakarta.validation.constraints.Min; // This validates minimum salary value
import jakarta.validation.constraints.NotBlank; // This validates string should not be blank
import jakarta.validation.constraints.NotNull; // This validates value should not be null
import lombok.Getter; // This generates getter methods
import lombok.Setter; // This generates setter methods

@Getter // Lombok generates getters for all fields
@Setter // Lombok generates setters for all fields
public class EmployeeRequestDto { // This DTO is used for create/update employee request

    @NotBlank(message = "Name is required") // Name cannot be empty or only spaces
    private String name; // This stores employee name coming from request

    @NotBlank(message = "Email is required") // Email cannot be blank
    @Email(message = "Email should be valid") // Email should be in valid format
    private String email; // This stores employee email coming from request

    @NotBlank(message = "Department is required") // Department cannot be blank
    private String department; // This stores employee department coming from request

    @NotNull(message = "Salary is required") // Salary cannot be null
    @Min(value = 1, message = "Salary must be greater than 0") // Salary should be minimum 1
    private Double salary; // This stores employee salary coming from request
}