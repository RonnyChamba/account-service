package com.serviciosrchamba.ec.accountservice.application.usecase.account;

import com.serviciosrchamba.ec.accountservice.domain.exception.ResourceNotFoundException;
import com.serviciosrchamba.ec.accountservice.domain.repository.AccountRepository;
import com.serviciosrchamba.ec.accountservice.infrastructure.mapper.IAccountMapperService;
import com.serviciosrchamba.ec.accountservice.infrastructure.model.AccountResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class GetAccountByIdUseCase {
    private final AccountRepository repository;
    private final IAccountMapperService mapper;

    public Mono<AccountResponse> execute(Long id) {
        return repository.findById(id)
                .map(mapper::toResponse)
                .switchIfEmpty(Mono.error(new ResourceNotFoundException("La cuenta con ID " + id + " no existe.")));
    }
}
