package com.example.config;

import com.example.models.Loan;
import jakarta.persistence.EntityManagerFactory;
import org.springframework.batch.item.database.JpaPagingItemReader;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class LoanReaderConfig {

    @Bean
    public JpaPagingItemReader<Loan> loanReader(
            EntityManagerFactory emf
    ) {

        JpaPagingItemReader<Loan> reader =
                new JpaPagingItemReader<>();

        reader.setEntityManagerFactory(emf);

        reader.setQueryString(
                "SELECT l FROM Loan l " +
                        "WHERE l.emiProcessed = false"
        );

        reader.setPageSize(5);

        return reader;
    }
}
