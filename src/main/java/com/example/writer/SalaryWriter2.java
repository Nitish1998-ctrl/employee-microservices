package com.example.writer;

import com.example.models.OutboxEvent;
import com.example.product.Events.SalaryProcessedEvent;
import com.example.kafkaProducer.BatchKafkaProducer;
import com.example.models.Employee;
import com.example.models.Payroll;
import com.example.models.PayrollDTO;
import com.example.repository.EmployeeRepository;
import com.example.repository.OutboxEventRepository;
import com.example.repository.PayrollRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.batch.item.Chunk;
import org.springframework.batch.item.ItemWriter;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import io.micrometer.tracing.Tracer;


@Component
@RequiredArgsConstructor
public class SalaryWriter2 implements ItemWriter<PayrollDTO> {


    private final Tracer tracer;
    private final PayrollRepository payrollRepository;
    private final EmployeeRepository employeeRepository;
    private final OutboxEventRepository outboxEventRepository;

    private final BatchKafkaProducer kafkaProducer;
    private final ObjectMapper objectMapper;


    @Override
    public void write(Chunk<? extends PayrollDTO> chunk) throws Exception {

        System.out.println(
                "CURRENT SPAN2 = " + tracer.currentSpan()
        );

        System.out.println(
                "Chunk Size = " + chunk.size()
        );

        List<Payroll> payrolls = new ArrayList<>();

        List<Employee> employees = new ArrayList<>();

        for (PayrollDTO dto : chunk) {

            payrolls.add(dto.getPayroll());

            Employee employee = dto.getEmployee();

            employee.setSalaryProcessed(true);

            employees.add(employee);
        }

        payrollRepository.saveAll(payrolls);

        employeeRepository.saveAll(employees);

        // Publish one event per employee

        System.out.println("Employees size = " + employees.size());

        for (Employee employee : employees) {

            System.out.println(
                    "Inside employee loop = " + employee.getId()
            );

            SalaryProcessedEvent event =
                    new SalaryProcessedEvent(
                            employee.getId(),
                            employee.getName(),
                            employee.getSalary(),
                            "SALARY_PROCESSED",
                            LocalDateTime.now()
                    );

            System.out.println("Event created");

   try {
       OutboxEvent outbox =
               OutboxEvent.builder()
                       .aggregateType("EMPLOYEE")
                       .aggregateId(employee.getId().toString())
                       .topic("salary-topic")
                       .payload(objectMapper.writeValueAsString(event))
                       .status("PENDING")
                       .retryCount(0)
                       .createdAt(LocalDateTime.now())
                       .build();

       System.out.println("Outbox built");

       outboxEventRepository.save(outbox);

       System.out.println("Outbox saved");
   }
   catch (Exception e) {
       e.printStackTrace();
   }
        }
//        for (Employee employee : employees) {
//
//            SalaryProcessedEvent event =
//                    new SalaryProcessedEvent(
//                            employee.getId(),
//                            employee.getName(),
//                            employee.getSalary(),
//                            "SALARY_PROCESSED",
//                            LocalDateTime.now()
//                    );
//
////            kafkaProducer.publish(
////                    "salary-topic",
////                    event
////            );
//
//            ObjectMapper mapper = new ObjectMapper();
//
//            OutboxEvent outbox =
//                    OutboxEvent.builder()
//                            .aggregateType("EMPLOYEE")
//                            .aggregateId(
//                                    employee.getId().toString()
//                            )
//                            .topic("salary-topic")
//                            .payload(
//                                    mapper.writeValueAsString(event)
//                            )
//                            .status("PENDING")
//                            .retryCount(0)
//                            .createdAt(LocalDateTime.now())
//                            .build();
//
//            outboxEventRepository.save(outbox);
//
//            System.out.println(
//                    "Salary Event Published for Employee : "
//                            + employee.getName()
//            );
//        }
    }
}
