package com.example.config;

import com.example.processor.EmployeeProcessor;
import com.example.writer.EmployeeWriter;
import com.example.models.Employee;
import com.example.models.EmployeeCsvDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.configuration.annotation.EnableBatchProcessing;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.item.file.FlatFileItemReader;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.PlatformTransactionManager;

@Configuration
@EnableBatchProcessing
@RequiredArgsConstructor
public class BatchConfig {

    private final JobRepository jobRepository;

    private final PlatformTransactionManager transactionManager;

    private final FlatFileItemReader<EmployeeCsvDTO> reader;

    private final EmployeeProcessor processor;

    private final EmployeeWriter writer;

    @Bean
    public Step employeeStep() {

        return new StepBuilder(
                "employeeStep",
                jobRepository
        )
                .<EmployeeCsvDTO, Employee>chunk(
                        2,
                        transactionManager
                )

                .reader(reader)
                .processor(processor)
                .writer(writer)
                .faultTolerant()

                .retry(Exception.class)
                .retryLimit(3)

                .skip(Exception.class)
                .skipLimit(5)

                .build();
    }

    @Bean
    public Job employeeJob() {

        return new JobBuilder(
                "employeeJob",
                jobRepository
        )
                .start(employeeStep())
                .build();
    }
}
