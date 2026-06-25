package com.ltts.employeemanagement.exception; // This class belongs to exception package

import com.ltts.employeemanagement.response.ErrorResponse; // This imports common error response
import org.springframework.http.HttpStatus; // This provides HTTP status codes
import org.springframework.http.ResponseEntity; // This returns response with status code
import org.springframework.web.bind.MethodArgumentNotValidException; // This handles validation errors
import org.springframework.web.bind.annotation.ExceptionHandler; // This handles specific exception
import org.springframework.web.bind.annotation.RestControllerAdvice; // This applies exception handling globally

import java.time.LocalDateTime; // This gives current time
import java.util.HashMap; // This creates map for field errors
import java.util.Map; // This stores field errors

@RestControllerAdvice // This handles exceptions globally for all REST controllers
public class GlobalExceptionHandler { // This class contains exception handlers

    @ExceptionHandler(EmployeeNotFoundException.class) // This handles employee not found exception
    public ResponseEntity<ErrorResponse> handleEmployeeNotFound(EmployeeNotFoundException exception) { // This returns 404 error response

        ErrorResponse errorResponse = new ErrorResponse( // Create common error response object
                false, // success is false because API failed
                exception.getMessage(), // actual error message
                HttpStatus.NOT_FOUND.value(), // 404 status code
                LocalDateTime.now(), // current timestamp
                null // no field errors for this case
        );

        return new ResponseEntity<>(errorResponse, HttpStatus.NOT_FOUND); // Return 404 Not Found
    }

    @ExceptionHandler(DuplicateEmployeeException.class) // This handles duplicate employee exception
    public ResponseEntity<ErrorResponse> handleDuplicateEmployee(DuplicateEmployeeException exception) { // This returns 400 error response

        ErrorResponse errorResponse = new ErrorResponse( // Create common error response object
                false, // success is false
                exception.getMessage(), // duplicate email message
                HttpStatus.BAD_REQUEST.value(), // 400 status code
                LocalDateTime.now(), // current timestamp
                null // no field errors
        );

        return new ResponseEntity<>(errorResponse, HttpStatus.BAD_REQUEST); // Return 400 Bad Request
    }

    @ExceptionHandler(MethodArgumentNotValidException.class) // This handles validation errors
    public ResponseEntity<ErrorResponse> handleValidationException(MethodArgumentNotValidException exception) { // This returns validation error response

        Map<String, String> fieldErrors = new HashMap<>(); // Create map to store field-specific errors

        exception.getBindingResult().getFieldErrors().forEach(error -> { // Loop over all validation errors
            fieldErrors.put(error.getField(), error.getDefaultMessage()); // Store field name and validation message
        });

        ErrorResponse errorResponse = new ErrorResponse( // Create common error response object
                false, // success is false
                "Validation failed", // common validation message
                HttpStatus.BAD_REQUEST.value(), // 400 status code
                LocalDateTime.now(), // current timestamp
                fieldErrors // field-wise validation errors
        );

        return new ResponseEntity<>(errorResponse, HttpStatus.BAD_REQUEST); // Return 400 Bad Request
    }
}