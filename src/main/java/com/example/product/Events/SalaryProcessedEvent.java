package com.example.product.Events;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SalaryProcessedEvent {

    private Long employeeId;

    private String employeeName;

    private Double salary;

    private String status;

    private LocalDateTime processedAt;
}
