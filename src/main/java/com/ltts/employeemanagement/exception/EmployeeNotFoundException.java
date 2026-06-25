package com.ltts.employeemanagement.exception; // This class belongs to exception package

public class EmployeeNotFoundException extends RuntimeException { // This is custom unchecked exception

    public EmployeeNotFoundException(String message) { // Constructor accepts error message
        super(message); // Passes message to parent RuntimeException class
    }
}