package com.example.repository;

import com.example.models.EmiSchedule;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface EmiRepository extends JpaRepository<EmiSchedule,Long> {
}
