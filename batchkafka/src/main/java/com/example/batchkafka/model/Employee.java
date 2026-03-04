package com.example.batchkafka.model;

import lombok.Data;

@Data
public class Employee {

    private String employeeId;
    private String firstName;
    private String lastName;
    private String email;

}