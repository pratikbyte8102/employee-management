package com.ltts.employeemanagement.response; // This class belongs to response package

import lombok.AllArgsConstructor; // This creates constructor with all fields
import lombok.Getter; // This creates getters
import lombok.NoArgsConstructor; // This creates empty constructor
import lombok.Setter; // This creates setters

import java.time.LocalDateTime; // This stores error time
import java.util.Map; // This stores validation field errors

@Getter // Lombok generates getters
@Setter // Lombok generates setters
@NoArgsConstructor // Lombok generates no-argument constructor
@AllArgsConstructor // Lombok generates all-argument constructor
public class ErrorResponse { // This class represents common error response

    private boolean success; // This tells API failed or not

    private String message; // This stores error message

    private int status; // This stores HTTP status code

    private LocalDateTime timestamp; // This stores error time

    private Map<String, String> fieldErrors; // This stores validation errors, can be null for normal errors
}