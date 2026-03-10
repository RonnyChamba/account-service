package com.serviciosrchamba.ec.accountservice.domain.repository;

import com.serviciosrchamba.ec.accountservice.domain.model.Account;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.math.BigDecimal;

public interface AccountRepository {

    Mono<Account> save(Account account);

    Mono<Account> findById(Long id);

    Flux<Account> findAll();

    Flux<Account> findAllByCustomerId(Long customerId);

    Mono<Boolean> existsById(Long id);

    Mono<Account> findByNumber(String number);

    Mono<Account> updateBalance(Long id, BigDecimal newBalance);

    Mono<Void> deleteLogical(Long id);

}
