package com.serviciosrchamba.ec.accountservice.infrastructure.persistence.repository;

import com.serviciosrchamba.ec.accountservice.infrastructure.persistence.entity.AccountEntity;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface PostgresAccountRepository extends ReactiveCrudRepository<AccountEntity, Long> {


    Mono<Boolean> existsByIdAndStatusTrue(Long id);

    Flux<AccountEntity> findAllByStatusIsTrue();

    Mono<AccountEntity> findByIdAndStatusTrue(Long id);

    Flux<AccountEntity> findAllByCustomerIdAndStatusIsTrue(Long customerId);

    Mono<AccountEntity> findByNumberAndStatusTrue(String number);
}
