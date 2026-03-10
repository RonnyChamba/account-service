package com.serviciosrchamba.ec.accountservice.domain.repository;

import reactor.core.publisher.Mono;

public interface CustomerServicePort {

    Mono<Boolean> existsCustomer(Long id);
}
