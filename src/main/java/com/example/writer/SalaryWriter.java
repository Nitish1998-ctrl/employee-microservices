package com.example.writer;

import com.example.models.Employee;
import com.example.models.Payroll;
import com.example.models.PayrollDTO;
import com.example.repository.EmployeeRepository;
import com.example.repository.PayrollRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.batch.item.Chunk;
import org.springframework.batch.item.ItemWriter;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
@RequiredArgsConstructor
public class SalaryWriter implements ItemWriter<PayrollDTO> {
    private final EmployeeRepository employeeRepository;
    private final PayrollRepository payrollRepository;


    @Override
    public void write(Chunk<? extends PayrollDTO> chunk) throws Exception {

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

        System.out.println(
                "Payroll Processed: " +
                        payrolls.size()
        );
    }
}
