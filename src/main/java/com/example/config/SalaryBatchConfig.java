package com.example.config;

import com.example.processor.SalaryProcessor;
import com.example.writer.SalaryWriter;
import com.example.models.Employee;
import com.example.models.PayrollDTO;
import com.example.writer.SalaryWriter2;
import lombok.RequiredArgsConstructor;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.configuration.annotation.EnableBatchProcessing;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.item.database.JpaPagingItemReader;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.PlatformTransactionManager;

@Configuration
@EnableBatchProcessing
@RequiredArgsConstructor
public class SalaryBatchConfig {

    private final JobRepository jobRepository;

    private final PlatformTransactionManager transactionManager;

    private final JpaPagingItemReader<Employee> employeeReader;

    private final SalaryProcessor salaryProcessor;

    private final SalaryWriter2 salaryWriter;

    @Bean
    public Step salaryStep() {

        return new StepBuilder(
                "salaryStep",
                jobRepository
        )
                .<Employee, PayrollDTO>chunk(
                        5,
                        transactionManager
                )

                .reader(employeeReader)

                .processor(salaryProcessor)

                .writer(salaryWriter)

                .faultTolerant()

                .retry(Exception.class)

                .retryLimit(3)

                .skip(Exception.class)

                .skipLimit(5)

                .build();
    }

    @Bean
    public Job salaryJob() {

        return new JobBuilder(
                "salaryJob",
                jobRepository
        )
                .start(salaryStep())
                .build();
    }
}
