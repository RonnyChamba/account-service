package com.serviciosrchamba.ec.accountservice.infrastructure.client.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TransactionEvent {

    private String accountNumber;
    private String movementType;
    private BigDecimal amount;
    private BigDecimal currentBalance;
    private Long clientId;
}
