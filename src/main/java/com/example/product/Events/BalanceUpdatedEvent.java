package com.example.product.Events;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BalanceUpdatedEvent {

    private Long accountId;

    private Double updatedBalance;

    private String transactionType;

    private LocalDateTime updatedAt;
}
