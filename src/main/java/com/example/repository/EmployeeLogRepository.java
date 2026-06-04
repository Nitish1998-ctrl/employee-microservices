package com.example.repository;

import com.example.Employee.EmployeeLog;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployeeLogRepository extends MongoRepository<EmployeeLog, String> {
}
