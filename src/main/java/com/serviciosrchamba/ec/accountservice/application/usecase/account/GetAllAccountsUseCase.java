package com.serviciosrchamba.ec.accountservice.application.usecase.account;

import com.serviciosrchamba.ec.accountservice.domain.repository.AccountRepository;
import com.serviciosrchamba.ec.accountservice.infrastructure.mapper.IAccountMapperService;
import com.serviciosrchamba.ec.accountservice.infrastructure.model.AccountResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

@Service
@RequiredArgsConstructor
public class GetAllAccountsUseCase {

    private final AccountRepository repository;
    private final IAccountMapperService accountMapperService;

    public Flux<AccountResponse> execute() {
        return repository.findAll()
                .map(accountMapperService::toResponse);
    }


}
