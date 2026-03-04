package com.example.batchkafka.processor;

import com.example.batchkafka.model.Employee;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.stereotype.Component;

@Component
public class EmployeeProcessor implements ItemProcessor<Employee, Employee> {

    @Override
    public Employee process(Employee employee) {

        employee.setFirstName(employee.getFirstName().toUpperCase());

        return employee;
    }

}