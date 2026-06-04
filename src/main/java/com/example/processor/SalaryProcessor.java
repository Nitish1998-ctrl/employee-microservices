package com.example.processor;

import com.example.models.Employee;
import com.example.models.Payroll;
import com.example.models.PayrollDTO;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class SalaryProcessor implements ItemProcessor<Employee, PayrollDTO> {

    @Override
    public PayrollDTO process(Employee employee) {

        double salary = employee.getSalary();

        // TAX = 10%
        double tax = salary * 0.10;

        // PF = 5%
        double pf = salary * 0.05;

        // NET SALARY
        double netSalary = salary - tax - pf;

        Payroll payroll = new Payroll();

        payroll.setEmployeeId(employee.getId());

        payroll.setEmployeeName(employee.getName());

        payroll.setBasicSalary(salary);

        payroll.setTaxAmount(tax);

        payroll.setPfAmount(pf);

        payroll.setNetSalary(netSalary);

        payroll.setProcessedDate(LocalDateTime.now());

        return new PayrollDTO(employee, payroll);
    }
}
