package com.ltts.employeemanagement.kafka; // This class belongs to kafka package

import org.springframework.kafka.annotation.KafkaListener; // This listens to Kafka topic
import org.springframework.stereotype.Service; // This marks this class as Spring service

@Service // Spring will create object of this class
public class EmployeeEventConsumer { // This class consumes employee events from Kafka

    @KafkaListener(topics = "employee-events", groupId = "employee-service-group") // This listens to employee-events topic
    public void consumeEmployeeEvent(String eventMessage) { // This method runs when message comes in topic

        System.out.println("Kafka event consumed: " + eventMessage); // Print consumed message
    }
}