package com.example.product.Events;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class StatementGeneratedEvent {

    private Long accountId;

    private String statementMonth;

    private Double closingBalance;

    private LocalDateTime generatedAt;
}
