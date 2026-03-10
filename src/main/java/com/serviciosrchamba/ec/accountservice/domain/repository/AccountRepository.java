package com.serviciosrchamba.ec.accountservice.domain.repository;

import com.serviciosrchamba.ec.accountservice.domain.model.Account;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface AccountRepository {

    Mono<Account> save(Account account);

    Mono<Account> findById(Long id);

    Flux<Account> findAll();

    Mono<Boolean> existsById(Long id);

    Mono<Void> deleteLogical(Long id);

}
