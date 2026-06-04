package com.example.writer;

import com.example.kafkaProducer.EmployeeKafkaProducer;
import com.example.models.Employee;
import com.example.repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.batch.item.Chunk;
import org.springframework.batch.item.ItemWriter;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class EmployeeWriter implements ItemWriter<Employee> {

    private final EmployeeRepository repository;

    private final EmployeeKafkaProducer kafkaProducer;

    @Override
    public void write( Chunk<? extends Employee> employees) {

        repository.saveAll(employees.getItems());

        employees.forEach(kafkaProducer::publishEmployee);

        System.out.println(
                "Saved Employees: " + employees.size()
        );
    }
}
