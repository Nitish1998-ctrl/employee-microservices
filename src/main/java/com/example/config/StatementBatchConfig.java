package com.example.config;

import com.example.models.BankTransaction;
import com.example.processor.StatementProcessor;
import com.example.writer.StatementWriter;
import com.example.models.Account;
import com.example.models.AccountStatement;
import com.example.writer.StatementWriter2;
import lombok.RequiredArgsConstructor;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.item.ItemReader;
import org.springframework.batch.item.data.RepositoryItemReader;
import org.springframework.batch.item.database.JpaPagingItemReader;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.domain.Sort;
import org.springframework.transaction.PlatformTransactionManager;

import java.util.Collections;

@Configuration
@RequiredArgsConstructor
public class StatementBatchConfig {

    private final JobRepository jobRepository;

    private final PlatformTransactionManager transactionManager;

    private final JpaPagingItemReader<BankTransaction> transactionReader;

    private final StatementProcessor statementProcessor;

    private final StatementWriter2 statementWriter;

    @Bean
    public Step statementStep() {

        return new StepBuilder(
                "statementStep",
                jobRepository
        )
                .<BankTransaction, AccountStatement>chunk(
                        10,
                        transactionManager
                )

                .reader(transactionReader)

                .processor(statementProcessor)

                .writer(statementWriter)

                .faultTolerant()

                .skip(Exception.class)
                .skipLimit(5)

                .build();
    }

    @Bean
    public Job statementJob() {

        return new JobBuilder(
                "statementJob",
                jobRepository
        )
                .start(statementStep())
                .build();
    }
}
