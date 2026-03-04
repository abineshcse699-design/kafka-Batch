package com.example.batchkafka.consumer;
import com.example.batchkafka.model.Employee;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class EmployeeConsumer {

    @KafkaListener(

            topics = "EMPLOYEE",
            groupId = "employee-group"

    )
    public void consume(Employee employee) {

        System.out.println("=================================");
        System.out.println("Message Received from Kafka");
        System.out.println("Employee ID : " + employee.getEmployeeId());
        System.out.println("First Name  : " + employee.getFirstName());
        System.out.println("Last Name   : " + employee.getLastName());
        System.out.println("Email       : " + employee.getEmail());
        System.out.println("=================================");

    }

}
