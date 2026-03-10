package com.serviciosrchamba.ec.accountservice.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Account {
    private Long id;
    private String number;
    private String type;
    private Double initialBalance;
    private Boolean status;
    private Long customerId;
}
