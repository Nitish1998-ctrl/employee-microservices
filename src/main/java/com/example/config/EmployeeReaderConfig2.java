package com.example.config;

import com.example.models.Employee;
import jakarta.persistence.EntityManagerFactory;
import org.springframework.batch.item.database.JpaPagingItemReader;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class EmployeeReaderConfig2 {

    @Bean
    public JpaPagingItemReader<Employee> employeeReader(
            EntityManagerFactory entityManagerFactory
    ) {

        JpaPagingItemReader<Employee> reader =
                new JpaPagingItemReader<>();

        reader.setEntityManagerFactory(entityManagerFactory);

        reader.setQueryString(
                "SELECT e FROM Employee e " +
                        "WHERE e.salaryProcessed = false"
        );

        reader.setPageSize(5);

        return reader;
    }
}
