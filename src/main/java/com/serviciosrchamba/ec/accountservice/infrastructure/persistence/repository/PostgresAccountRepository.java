package com.serviciosrchamba.ec.accountservice.infrastructure.persistence.repository;

import com.serviciosrchamba.ec.accountservice.infrastructure.persistence.entity.AccountEntity;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;

public interface PostgresAccountRepository extends ReactiveCrudRepository<AccountEntity, Long> {
}
