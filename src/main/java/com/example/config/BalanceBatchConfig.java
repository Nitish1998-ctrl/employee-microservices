package com.example.config;

import com.example.processor.BalanceUpdateProcessor;
import com.example.writer.BalanceUpdateWriter;
import com.example.models.BankTransaction;
import com.example.models.EmiSchedule;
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
public class BalanceBatchConfig {

    private final JobRepository jobRepository;

    private final PlatformTransactionManager transactionManager;

    private final JpaPagingItemReader<EmiSchedule> emiReader;

    private final BalanceUpdateProcessor processor;

    private final BalanceUpdateWriter writer;

    @Bean
    public Step balanceStep() {

        return new StepBuilder(
                "balanceStep",
                jobRepository
        )

                .<EmiSchedule, BankTransaction>chunk(
                        5,
                        transactionManager
                )

                .reader(emiReader)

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
    public Job balanceJob() {

        return new JobBuilder(
                "balanceJob",
                jobRepository
        )

                .start(balanceStep())

                .build();
    }
}
