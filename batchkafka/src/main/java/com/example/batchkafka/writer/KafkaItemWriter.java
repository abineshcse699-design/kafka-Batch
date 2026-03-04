package com.example.batchkafka.writer;

import com.example.batchkafka.model.Employee;
import lombok.extern.slf4j.Slf4j;
import org.springframework.batch.item.Chunk;
import org.springframework.batch.item.ItemWriter;
import org.springframework.kafka.core.KafkaTemplate;

@Slf4j
public class KafkaItemWriter implements ItemWriter<Employee> {

    private final KafkaTemplate<String, Employee> kafkaTemplate;

    public KafkaItemWriter(KafkaTemplate<String, Employee> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    @Override
    public void write(Chunk<? extends Employee> chunk) {

        for (Employee employee : chunk.getItems()) {

            kafkaTemplate.send(
                    "EMPLOYEE",
                    employee.getEmployeeId(),
                    employee
            );

            log.info("Published to Kafka: {}", employee);
        }

        kafkaTemplate.flush();
    }
}