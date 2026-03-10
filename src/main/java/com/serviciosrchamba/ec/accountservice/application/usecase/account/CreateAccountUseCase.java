package com.serviciosrchamba.ec.accountservice.application.usecase.account;

import com.serviciosrchamba.ec.accountservice.domain.exception.ResourceNotFoundException;
import com.serviciosrchamba.ec.accountservice.domain.repository.AccountRepository;
import com.serviciosrchamba.ec.accountservice.domain.repository.CustomerServicePort;
import com.serviciosrchamba.ec.accountservice.infrastructure.mapper.IAccountMapperService;
import com.serviciosrchamba.ec.accountservice.infrastructure.model.AccountRequest;
import com.serviciosrchamba.ec.accountservice.infrastructure.model.AccountResponse;
import lombok.RequiredArgsConstructor;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class CreateAccountUseCase {

    private static final Logger LOGGER = LogManager.getLogger(CreateAccountUseCase.class);

    private final AccountRepository accountRepository;
    private final CustomerServicePort customerServicePort;
    private final IAccountMapperService accountMapperService;

    public Mono<AccountResponse> execute(Mono<AccountRequest> request) {

        LOGGER.info("Req CreateAccountUseCase: {}", request);
        return request.flatMap(req ->
                customerServicePort.existsCustomer(req.getCustomerId())
                        .flatMap(exists -> {
                            if (!exists) {
                                return Mono.error(new ResourceNotFoundException("No se puede crear la cuenta. El cliente " + req.getCustomerId() + " no existe."));
                            }
                            return Mono.just(req)
                                    .map(accountMapperService::toDomain)
                                    .flatMap(accountRepository::save)
                                    .map(accountMapperService::toResponse);
                        })
        );
    }
}
