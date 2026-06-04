package com.example.config;

import com.example.models.BankTransaction;
import jakarta.persistence.EntityManagerFactory;
import org.springframework.batch.item.database.JpaPagingItemReader;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class TransactionReaderConfig {

    @Bean
    public JpaPagingItemReader<BankTransaction>
    transactionReader(
            EntityManagerFactory emf
    ) {

        JpaPagingItemReader<BankTransaction> reader =
                new JpaPagingItemReader<>();

        reader.setEntityManagerFactory(emf);

        reader.setQueryString(
                "SELECT t FROM BankTransaction t"
        );

        reader.setPageSize(10);

        return reader;
    }
}
