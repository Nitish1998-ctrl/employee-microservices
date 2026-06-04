package com.example.config;

import com.example.models.EmployeeCsvDTO;
import org.springframework.batch.item.file.FlatFileItemReader;
import org.springframework.batch.item.file.mapping.BeanWrapperFieldSetMapper;
import org.springframework.batch.item.file.mapping.DefaultLineMapper;
import org.springframework.batch.item.file.transform.DelimitedLineTokenizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;

@Configuration
public class EmployeeReaderConfig {

        @Bean
        public FlatFileItemReader<EmployeeCsvDTO> reader() {

            FlatFileItemReader<EmployeeCsvDTO> reader =
                    new FlatFileItemReader<>();

            reader.setResource(
                    new ClassPathResource("employee.csv")
            );

            reader.setLinesToSkip(1);

            DelimitedLineTokenizer tokenizer =
                    new DelimitedLineTokenizer();

            tokenizer.setNames(
                    "name",
                    "department",
                    "salary"
            );

            BeanWrapperFieldSetMapper<EmployeeCsvDTO> mapper =
                    new BeanWrapperFieldSetMapper<>();

            mapper.setTargetType(EmployeeCsvDTO.class);

            DefaultLineMapper<EmployeeCsvDTO> lineMapper =
                    new DefaultLineMapper<>();

            lineMapper.setLineTokenizer(tokenizer);
            lineMapper.setFieldSetMapper(mapper);

            reader.setLineMapper(lineMapper);

            return reader;
        }
}
