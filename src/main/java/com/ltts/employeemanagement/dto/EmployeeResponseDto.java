package com.ltts.employeemanagement.dto; // This class belongs to dto package

import lombok.AllArgsConstructor; // This generates constructor with all fields
import lombok.Getter; // This generates getter methods
import lombok.NoArgsConstructor; // This generates default constructor
import lombok.Setter; // This generates setter methods

import java.time.LocalDateTime; // This stores date and time

@Getter // Lombok generates getters for all fields
@Setter // Lombok generates setters for all fields
@NoArgsConstructor // Lombok generates no-argument constructor
@AllArgsConstructor // Lombok generates constructor with all fields
public class EmployeeResponseDto { // This DTO is used for employee API response

    private Long id; // This stores employee id

    private String name; // This stores employee name

    private String email; // This stores employee email

    private String department; // This stores employee department

    private Double salary; // This stores employee salary
    private boolean deleted; // This tells whether employee is deleted or active
    private LocalDateTime createdAt; // This stores employee created time

    private LocalDateTime updatedAt; // This stores employee updated time
}