package com.ltts.employeemanagement.controller; // This class is inside controller package

import org.springframework.web.bind.annotation.GetMapping; // This is used to create GET API
import org.springframework.web.bind.annotation.RestController; // This marks this class as REST API controller

@RestController // This tells Spring Boot that this class will handle REST API requests
public class HelloController { // This is our first controller class

    @GetMapping("/hello") // This maps GET request of /hello URL to this method
    public String hello() { // This method runs when /hello API is called
        return "Hello, LTTS Spring Boot Project Started"; // This response is returned to browser/Postman
    }
}