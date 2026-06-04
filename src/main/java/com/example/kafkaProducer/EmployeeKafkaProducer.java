package com.example.kafkaProducer;

import com.example.models.Employee;
import com.example.product.models.EmployeeEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EmployeeKafkaProducer {

    private final KafkaTemplate<String, Object> kafkaTemplate;


    public void publishEmployee(
            Employee employee){

        System.out.println("Employee received = " + employee);

        EmployeeEvent event =
                EmployeeEvent.builder()
                        .id(employee.getId())
                        .name(employee.getName())
                        .department(employee.getDepartment())
                        .productName("Iphone")
                        .build();

        System.out.println("Sending event = " + event);

        kafkaTemplate.send(
                "employee-topic",
                event
        );
    }
}
