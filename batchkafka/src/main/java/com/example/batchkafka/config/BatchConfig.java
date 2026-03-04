package com.example.batchkafka.config;

import com.example.batchkafka.model.Employee;
import com.example.batchkafka.processor.EmployeeProcessor;
import com.example.batchkafka.writer.KafkaItemWriter;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.launch.JobLauncher;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.core.JobParametersBuilder;
import org.springframework.batch.item.database.JdbcPagingItemReader;
import org.springframework.batch.item.database.builder.JdbcBatchItemWriterBuilder;
import org.springframework.batch.item.file.FlatFileItemReader;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.transaction.PlatformTransactionManager;

@Configuration
public class BatchConfig {

    // WRITER

    @Bean
    public KafkaItemWriter kafkaItemWriter(KafkaTemplate<String, Employee> template) {
        return new KafkaItemWriter(template);
    }

    //  STEP

    @Bean
    public Step employeeStep(JobRepository jobRepository,
                             PlatformTransactionManager transactionManager,
                             JdbcPagingItemReader<Employee> dbreader,
                             EmployeeProcessor processor,
                             KafkaItemWriter writer) {

        return new StepBuilder("employeeStep", jobRepository)
                .<Employee, Employee>chunk(3, transactionManager)
                .reader(dbreader)
                .processor(processor)
                .writer(writer)
                .build();
    }

    // JOB

    @Bean
    public Job employeeJob(JobRepository jobRepository,
                           Step employeeStep) {

        return new JobBuilder("employeeJob", jobRepository)
                .start(employeeStep)
                .build();
    }

    //  AUTO RUN ON START

    @Bean
    public CommandLineRunner runJob(JobLauncher jobLauncher,
                                    Job employeeJob) {

        return args -> {
            jobLauncher.run(employeeJob,
                    new JobParametersBuilder()
                            .addLong("time", System.currentTimeMillis()) // unique parameter
                            .toJobParameters());
        };
    }
}

