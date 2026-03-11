package com.serviciosrchamba.ec.accountservice.infrastructure.producer;

import com.serviciosrchamba.ec.accountservice.application.usecase.account.CreateAccountUseCase;
import com.serviciosrchamba.ec.accountservice.domain.repository.MessageProducerPort;
import com.serviciosrchamba.ec.accountservice.infrastructure.client.dto.TransactionEvent;
import lombok.RequiredArgsConstructor;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class KafkaTransactionProducer implements MessageProducerPort {

    private static final Logger LOGGER = LogManager.getLogger(KafkaTransactionProducer.class);
    private final KafkaTemplate<String, Object> kafkaTemplate;
    private static final String TOPIC = "transaction-events";

    @Override
    public void sendTransactionEvent(TransactionEvent event) {

        LOGGER.info("Enviando evento de transacción a Kafka: {}", event);
        this.kafkaTemplate.send(TOPIC, event);
    }
}
