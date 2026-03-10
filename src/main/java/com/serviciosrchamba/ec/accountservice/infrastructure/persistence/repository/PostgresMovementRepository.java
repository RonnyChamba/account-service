package com.serviciosrchamba.ec.accountservice.infrastructure.persistence.repository;

import com.serviciosrchamba.ec.accountservice.infrastructure.persistence.entity.MovementEntity;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;

public interface PostgresMovementRepository extends ReactiveCrudRepository<MovementEntity, Long> {
}
