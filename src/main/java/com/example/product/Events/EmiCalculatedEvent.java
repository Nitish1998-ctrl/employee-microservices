package com.example.product.Events;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EmiCalculatedEvent {
    private Long loanId;

    private Long employeeId;

    private Double emiAmount;

    private String status;

    private LocalDateTime generatedAt;
}
