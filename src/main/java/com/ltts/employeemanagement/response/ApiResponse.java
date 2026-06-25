package com.ltts.employeemanagement.response; // This class belongs to response package

import lombok.AllArgsConstructor; // This creates constructor with all fields
import lombok.Getter; // This creates getter methods
import lombok.NoArgsConstructor; // This creates empty constructor
import lombok.Setter; // This creates setter methods

@Getter // Lombok generates getters
@Setter // Lombok generates setters
@NoArgsConstructor // Lombok generates no-argument constructor
@AllArgsConstructor // Lombok generates constructor with all fields
public class ApiResponse<T> { // T means this response can hold any type of data

    private boolean success; // This tells whether API was successful or not

    private String message; // This stores response message

    private T data; // This stores actual response data
}