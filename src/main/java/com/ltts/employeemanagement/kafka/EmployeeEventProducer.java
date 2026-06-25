package com.ltts.employeemanagement.kafka; // This class belongs to kafka package

import lombok.RequiredArgsConstructor; // This creates constructor for final fields
import org.springframework.kafka.core.KafkaTemplate; // This is used to send messages to Kafka
import org.springframework.stereotype.Service; // This marks this class as Spring service

@RequiredArgsConstructor // Lombok creates constructor for KafkaTemplate
@Service // Spring will create object of this class
public class EmployeeEventProducer { // This class publishes employee events to Kafka

    private static final String TOPIC_NAME = "employee-events"; // This is Kafka topic name

    private final KafkaTemplate<String, String> kafkaTemplate; // This is used to send message to Kafka

    public void sendEmployeeEvent(String eventMessage) { // This method sends employee event message

        kafkaTemplate.send(TOPIC_NAME, eventMessage); // Send message to employee-events topic

        System.out.println("Kafka event published: " + eventMessage); // Print message in console
    }
}