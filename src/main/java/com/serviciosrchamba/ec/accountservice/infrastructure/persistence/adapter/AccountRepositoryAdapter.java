package com.serviciosrchamba.ec.accountservice.infrastructure.persistence.adapter;

import com.serviciosrchamba.ec.accountservice.domain.model.Account;
import com.serviciosrchamba.ec.accountservice.domain.repository.AccountRepository;
import com.serviciosrchamba.ec.accountservice.infrastructure.persistence.mapper.IAccountPersistenceMapperService;
import com.serviciosrchamba.ec.accountservice.infrastructure.persistence.repository.PostgresAccountRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.math.BigDecimal;


@Service
@RequiredArgsConstructor
public class AccountRepositoryAdapter implements AccountRepository {

    private final PostgresAccountRepository repository;
    private final IAccountPersistenceMapperService mapperService;

    @Override
    @Transactional
    public Mono<Account> save(Account account) {
        return Mono.just(account)
                .map(mapperService::toEntity)
                .flatMap(repository::save)
                .map(mapperService::toDomain);
    }

    @Override
    @Transactional(readOnly = true)
    public Mono<Account> findById(Long id) {
        return repository.findByIdAndStatusTrue(id)
                .map(mapperService::toDomain);
    }

    @Override
    @Transactional(readOnly = true)
    public Flux<Account> findAll() {
        return repository.findAllByStatusIsTrue()
                .map(mapperService::toDomain);
    }

    @Override
    public Flux<Account> findAllByCustomerId(Long customerId) {
        return repository.findAllByCustomerIdAndStatusIsTrue(customerId)
                .map(mapperService::toDomain);
    }

    @Override
    @Transactional(readOnly = true)
    public Mono<Boolean> existsById(Long id) {
        return repository.existsByIdAndStatusTrue(id);
    }

    @Override
    @Transactional(readOnly = true)
    public Mono<Account> findByNumber(String number) {
        return repository.findByNumberAndStatusTrue(number)
                .map(mapperService::toDomain);
    }

    @Override
    @Transactional
    public Mono<Account> updateBalance(Long id, BigDecimal newBalance) {
        return repository.findByIdAndStatusTrue(id)
                .switchIfEmpty(Mono.empty())
                .flatMap(account -> {
                    account.setInitialBalance(newBalance);
                    return repository.save(account);
                })
                .map(mapperService::toDomain);
    }

    @Override
    @Transactional
    public Mono<Void> deleteLogical(Long id) {
        return repository.findById(id)
                .switchIfEmpty(Mono.empty())
                .flatMap(account -> {
                    account.setStatus(false);
                    return repository.save(account);
                })
                .then();
    }
}
