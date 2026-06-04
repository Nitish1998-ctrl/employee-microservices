package com.example.repository;

import com.example.models.Employee;
import com.example.models.EmployeeDocument;
import org.springframework.data.elasticsearch.repository.ElasticsearchRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployeeElasticRepository extends ElasticsearchRepository<EmployeeDocument, Long> {
}
