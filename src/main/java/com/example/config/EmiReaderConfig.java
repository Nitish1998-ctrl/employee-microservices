package com.example.config;

import com.example.models.EmiSchedule;
import jakarta.persistence.EntityManagerFactory;
import org.springframework.batch.item.database.JpaPagingItemReader;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class EmiReaderConfig {

    @Bean
    public JpaPagingItemReader<EmiSchedule> emiReader(
            EntityManagerFactory emf
    ) {

        JpaPagingItemReader<EmiSchedule> reader =
                new JpaPagingItemReader<>();

        reader.setEntityManagerFactory(emf);

        reader.setQueryString(
                "SELECT e FROM EmiSchedule e " +
                        "WHERE e.emiPaid = false"
        );

        reader.setPageSize(20);

        // IMPORTANT
        reader.setTransacted(false);

        return reader;
    }
}
