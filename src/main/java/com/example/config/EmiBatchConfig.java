package com.example.config;

import com.example.processor.EmiProcessor;
import com.example.writer.EmiWriter;
import com.example.models.EmiCalculationDTO;
import com.example.models.Loan;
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
public class EmiBatchConfig {

    private final JobRepository jobRepository;

    private final PlatformTransactionManager transactionManager;

    private final JpaPagingItemReader<Loan> loanReader;

    private final EmiProcessor emiProcessor;

    private final EmiWriter emiWriter;

    @Bean
    public Step emiStep() {

        return new StepBuilder(
                "emiStep",
                jobRepository
        )

                .<Loan, EmiCalculationDTO>chunk(
                        2,
                        transactionManager
                )

                .reader(loanReader)

                .processor(emiProcessor)

                .writer(emiWriter)

                .faultTolerant()

                .retry(Exception.class)

                .retryLimit(3)

                .skip(Exception.class)

                .skipLimit(5)

                .build();
    }

    @Bean
    public Job emiJob() {

        return new JobBuilder(
                "emiJob",
                jobRepository
        )

                .start(emiStep())

                .build();
    }
}
