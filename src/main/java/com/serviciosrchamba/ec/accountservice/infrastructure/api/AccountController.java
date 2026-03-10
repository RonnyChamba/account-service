package com.serviciosrchamba.ec.accountservice.infrastructure.api;

import com.serviciosrchamba.ec.accountservice.application.usecase.account.CreateAccountUseCase;
import com.serviciosrchamba.ec.accountservice.application.usecase.account.DeleteAccountUseCase;
import com.serviciosrchamba.ec.accountservice.application.usecase.account.GetAccountByIdUseCase;
import com.serviciosrchamba.ec.accountservice.application.usecase.account.GetAllAccountsUseCase;
import com.serviciosrchamba.ec.accountservice.infrastructure.model.AccountRequest;
import com.serviciosrchamba.ec.accountservice.infrastructure.model.AccountResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequiredArgsConstructor
public class AccountController implements AccountApi {

    private final CreateAccountUseCase createAccountUseCase;
    private final GetAllAccountsUseCase getAllAccountsUseCase;
    private final DeleteAccountUseCase deleteAccountUseCase;
    private final GetAccountByIdUseCase getAccountByIdUseCase;

    @Override
    public Mono<ResponseEntity<AccountResponse>> createAccount(Mono<AccountRequest> accountRequest, ServerWebExchange exchange) {
        return createAccountUseCase.execute(accountRequest)
                .map(response -> ResponseEntity.status(HttpStatus.CREATED).body(response));
    }

    @Override
    public Mono<ResponseEntity<Void>> deleteAccountById(Long id, ServerWebExchange exchange) {
        return deleteAccountUseCase.execute(id)
                .thenReturn(ResponseEntity.noContent().build());
    }

    @Override
    public Mono<ResponseEntity<AccountResponse>> getAccountById(Long id, ServerWebExchange exchange) {
        return getAccountByIdUseCase.execute(id)
                .map(ResponseEntity::ok);
    }

    @Override
    public Mono<ResponseEntity<Flux<AccountResponse>>> getAllAccounts(ServerWebExchange exchange) {
        return Mono.just(ResponseEntity.ok(getAllAccountsUseCase.execute()));
    }
}
