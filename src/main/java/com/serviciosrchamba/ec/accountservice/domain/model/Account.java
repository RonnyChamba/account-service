package com.serviciosrchamba.ec.accountservice.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Account {
    private Long id;
    private String number;
    private String type;
    private BigDecimal initialBalance;
    private Boolean status;
    private Long customerId;
}
