package com.ltts.employeemanagement.exception; // This class belongs to exception package

public class DuplicateEmployeeException extends RuntimeException { // This is custom unchecked exception

    public DuplicateEmployeeException(String message) { // This constructor accepts error message
        super(message); // This passes message to RuntimeException parent class
    }
}