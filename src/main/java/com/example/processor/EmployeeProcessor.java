package com.example.processor;

import com.example.models.Employee;
import com.example.models.EmployeeCsvDTO;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.stereotype.Component;

@Component
public class EmployeeProcessor implements ItemProcessor<EmployeeCsvDTO, Employee> {

    @Override
    public Employee process(EmployeeCsvDTO dto) {

        Employee employee = new Employee();
        System.out.println("PROCESSING: " + dto);

        employee.setName(dto.getName());

        employee.setDepartment(
                dto.getDepartment().toUpperCase()
        );

        employee.setSalary(
                dto.getSalary() + 1000
        );

        return employee;
    }
}
