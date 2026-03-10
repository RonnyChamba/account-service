package com.serviciosrchamba.ec.accountservice.infrastructure.persistence.repository;

import com.serviciosrchamba.ec.accountservice.infrastructure.persistence.entity.MovementEntity;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Flux;

import java.time.LocalDateTime;

public interface PostgresMovementRepository extends ReactiveCrudRepository<MovementEntity, Long> {

    Flux<MovementEntity> findByAccountIdAndCreatedAtBetween(Long accountId, LocalDateTime start, LocalDateTime end);
}
