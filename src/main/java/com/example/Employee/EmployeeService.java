package com.example.Employee;
import com.example.exception.EmployeeNotFoundException;
import com.example.kafkaProducer.EmployeeKafkaProducer;
import com.example.kafkaProducer.KafkaProducerService;
import com.example.models.Employee;
import com.example.models.EmployeeDTO;

import com.example.models.EmployeeDocument;
import com.example.models.LeaveRequest;
import com.example.repository.EmployeeElasticRepository;
import com.example.repository.EmployeeLogRepository;
import com.example.repository.EmployeeRepository;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepo;
    private final EmployeeLogRepository logRepo;
    private final KafkaProducerService kafkaProducerService;
    private final EmployeeKafkaProducer employeeKafkaProducer;
    private final EmployeeElasticRepository  employeeElasticRepo;

    public EmployeeService(EmployeeRepository employeeRepo,
                           EmployeeLogRepository logRepo,
                           KafkaProducerService kafkaProducerService,
                           EmployeeKafkaProducer employeeKafkaProducer, EmployeeElasticRepository employeeElasticRepo) {
        this.employeeRepo = employeeRepo;
        this.logRepo = logRepo;
        this.kafkaProducerService=kafkaProducerService;
        this.employeeKafkaProducer = employeeKafkaProducer;
        this.employeeElasticRepo = employeeElasticRepo;
    }

    @CacheEvict(value = "employees", key = "'allEmployees'", beforeInvocation = true)
    public Employee saveEmployee(EmployeeDTO dto) {

        // Convert DTO → Entity
        Employee employee = new Employee();
        employee.setName(dto.getName());
        employee.setDepartment(dto.getDepartment());
        employee.setSalary(dto.getSalary());

        // Save in PostgreSQL
        Employee savedEmployee = employeeRepo.save(employee);
        System.out.println("Saved Employee received = " + savedEmployee);

        EmployeeDocument employeeDocument = new EmployeeDocument();
         employeeDocument.setName(dto.getName());
         employeeDocument.setDepartment(dto.getDepartment());
         employeeDocument.setSalary(dto.getSalary());

         employeeElasticRepo.save(employeeDocument);

        employeeKafkaProducer
                .publishEmployee(
                        savedEmployee
                );

        // Send log to Kafka
        String logMessage = "Employee Created: ID=" + savedEmployee.getId();
        //String logMessage ="fail";
        kafkaProducerService.sendLog(logMessage);


        return savedEmployee;

//        // Create log for MongoDB
//        EmployeeLog log = new EmployeeLog();
//        log.setEmployeeId(savedEmployee.getId());
//        log.setAction("EMPLOYEE_CREATED");
//        log.setTimestamp(java.time.LocalDateTime.now().toString());
//
//        // Save in MongoDB
//        logRepo.save(log);
//
//        return savedEmployee;
    }

//    public Employee saveEmployee(EmployeeDTO dto) {
//
//        Employee employee = new Employee();
//        employee.setName(dto.getName());
//        employee.setDepartment(dto.getDepartment());
//        employee.setSalary(dto.getSalary());
//
//        return repository.save(employee);
//    }

    @Cacheable(value = "employees", key = "'allEmployees'")
    public List<EmployeeDTO> getAllEmployees() {
        return employeeRepo.findAll()
                .stream()
                .map(employee -> {

                    EmployeeDTO dto = new EmployeeDTO();
                    dto.setName(employee.getName());
                    dto.setDepartment(employee.getDepartment());
                    dto.setSalary(employee.getSalary());

                    return dto;
                })
                .toList();
    }

    public LeaveRequest applyLeave(LeaveRequest request) {

        // Build chain
        Approver teamLead = new TeamLead();
        Approver manager = new Manager();
        Approver director = new Director();

        teamLead.setNextApprover(manager);
        manager.setNextApprover(director);

        // Start approval process
        teamLead.approve(request);

        return request;
    }

    @CacheEvict(
            value = "employees",
            key = "'allEmployees'",
            beforeInvocation = true
    )
    public Employee updateEmployee(
            Long id,
            EmployeeDTO dto
    ) {

        Employee employee =
                employeeRepo.findById(id)
                        .orElseThrow(
                                () -> new EmployeeNotFoundException(
                                        "Employee not found with id: " + id
                                )
                        );

        employee.setName(
                dto.getName()
        );

        employee.setDepartment(
                dto.getDepartment()
        );

        employee.setSalary(
                dto.getSalary()
        );

        Employee updatedEmployee =
                employeeRepo.save(employee);

        String logMessage =
                "Employee Updated: ID="
                        + updatedEmployee.getId();

        kafkaProducerService
                .sendLog(logMessage);

        return updatedEmployee;
    }

    @CacheEvict(
            value = "employees",
            key = "'allEmployees'",
            beforeInvocation = true
    )
    public void deleteEmployee(
            Long id
    ) {

        Employee employee =
                employeeRepo.findById(id)
                        .orElseThrow(
                                () -> new EmployeeNotFoundException(
                                        "Employee not found with id: "
                                                + id
                                )
                        );

        employeeRepo.delete(employee);

        String logMessage =
                "Employee Deleted: ID="
                        + employee.getId();

        kafkaProducerService
                .sendLog(logMessage);
    }
}
