package com.serviciosrchamba.ec.accountservice.domain.repository;

import com.serviciosrchamba.ec.accountservice.infrastructure.client.dto.ExternalCustomerResponse;
import reactor.core.publisher.Mono;

public interface CustomerServicePort {

    Mono<Boolean> existsCustomer(Long id);

    Mono<ExternalCustomerResponse> getCustomerById(Long id);
}
