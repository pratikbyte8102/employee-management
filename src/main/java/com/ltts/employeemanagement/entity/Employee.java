package com.ltts.employeemanagement.entity; // This class belongs to entity package

import jakarta.persistence.Column; // This is used to customize database column behavior
import jakarta.persistence.Entity; // This tells JPA this class is a database entity
import jakarta.persistence.GeneratedValue; // This is used to auto-generate id
import jakarta.persistence.GenerationType; // This defines id generation strategy
import jakarta.persistence.Id; // This marks id as primary key
import jakarta.persistence.PrePersist; // This method runs before first insert
import jakarta.persistence.PreUpdate; // This method runs before update
import jakarta.persistence.Table; // This is used to give table name
import jakarta.validation.constraints.Email; // This validates email format
import jakarta.validation.constraints.Min; // This validates minimum salary value
import jakarta.validation.constraints.NotBlank; // This validates string should not be blank
import jakarta.validation.constraints.NotNull; // This validates value should not be null
import lombok.AllArgsConstructor; // This generates constructor with all fields
import lombok.Getter; // This generates getter methods
import lombok.NoArgsConstructor; // This generates no-argument constructor
import lombok.Setter; // This generates setter methods

import java.time.LocalDateTime; // This stores date and time

@Getter // Lombok generates getters for all fields
@Setter // Lombok generates setters for all fields
@NoArgsConstructor // Lombok generates default constructor
@AllArgsConstructor // Lombok generates constructor with all fields
@Entity // This tells Hibernate to create/manage table for this class
@Table(name = "employees") // This means table name will be employees
public class Employee { // This class represents employee table

    @Id // This marks id as primary key
    @GeneratedValue(strategy = GenerationType.IDENTITY) // This auto-generates id
    private Long id; // This stores employee id

    @NotBlank(message = "Name is required") // Name cannot be empty or only spaces
    private String name; // This stores employee name

    @NotBlank(message = "Email is required") // Email cannot be blank
    @Email(message = "Email should be valid") // Email should be valid format
    private String email; // This stores employee email

    @NotBlank(message = "Department is required") // Department cannot be blank
    private String department; // This stores employee department

    @NotNull(message = "Salary is required") // Salary cannot be null
    @Min(value = 1, message = "Salary must be greater than 0") // Salary must be at least 1
    private Double salary; // This stores employee salary
    private boolean deleted;

    @Column(updatable = false) // This means createdAt should not change during update
    private LocalDateTime createdAt; // This stores when employee was created

    private LocalDateTime updatedAt; // This stores when employee was last updated
    // This tells whether employee is soft deleted or active
    @PrePersist // This method runs automatically before inserting new employee
    public void onCreate() { // This method sets create and update time during insert
        this.createdAt = LocalDateTime.now(); // Set current time as createdAt
        this.updatedAt = LocalDateTime.now(); // Set current time as updatedAt
    }

    @PreUpdate // This method runs automatically before updating employee
    public void onUpdate() { // This method updates updatedAt during update
        this.updatedAt = LocalDateTime.now(); // Set current time as updatedAt
    }
}