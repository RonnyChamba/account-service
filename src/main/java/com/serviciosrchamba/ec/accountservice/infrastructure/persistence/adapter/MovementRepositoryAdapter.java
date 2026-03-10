package com.serviciosrchamba.ec.accountservice.infrastructure.persistence.adapter;

import com.serviciosrchamba.ec.accountservice.domain.model.Movement;
import com.serviciosrchamba.ec.accountservice.domain.repository.MovementRepository;
import com.serviciosrchamba.ec.accountservice.infrastructure.persistence.mapper.IMovementPersistenceMapperService;
import com.serviciosrchamba.ec.accountservice.infrastructure.persistence.repository.PostgresMovementRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class MovementRepositoryAdapter implements MovementRepository {

    private final PostgresMovementRepository repository;
    private final IMovementPersistenceMapperService mapper;

    @Override
    @Transactional
    public Mono<Movement> save(Movement movement) {
        return repository.save(mapper.toEntity(movement))
                .map(mapper::toDomain);
    }

    @Override
    public Mono<Movement> findById(Long id) {
        return repository.findById(id)
                .map(mapper::toDomain);
    }

    @Override
    public Flux<Movement> findAll() {
        return repository.findAll()
                .map(mapper::toDomain);
    }

    @Override
    public Flux<Movement> findByAccountIdAndDateBetween(Long accountId, LocalDateTime startDate, LocalDateTime endDate) {
        return repository.findByAccountIdAndCreatedAtBetween(accountId, startDate, endDate)
                .map(mapper::toDomain);
    }
}
