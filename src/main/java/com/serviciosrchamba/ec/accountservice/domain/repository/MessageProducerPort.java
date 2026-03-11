package com.serviciosrchamba.ec.accountservice.domain.repository;

import com.serviciosrchamba.ec.accountservice.infrastructure.client.dto.TransactionEvent;

public interface MessageProducerPort {
    void sendTransactionEvent(TransactionEvent event);
}
