package com.serviciosrchamba.ec.accountservice.application.usecase.movement;

import com.serviciosrchamba.ec.accountservice.domain.exception.InsufficientBalanceException;
import com.serviciosrchamba.ec.accountservice.domain.model.Account;
import com.serviciosrchamba.ec.accountservice.domain.model.Movement;
import com.serviciosrchamba.ec.accountservice.domain.repository.AccountRepository;
import com.serviciosrchamba.ec.accountservice.domain.repository.MessageProducerPort;
import com.serviciosrchamba.ec.accountservice.domain.repository.MovementRepository;
import com.serviciosrchamba.ec.accountservice.infrastructure.mapper.IAccountMapperService;
import com.serviciosrchamba.ec.accountservice.infrastructure.model.MovementRequest;
import com.serviciosrchamba.ec.accountservice.infrastructure.model.MovementResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import java.math.BigDecimal;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;


@ExtendWith(MockitoExtension.class)
class CreateMovementUseCaseTest {

    @Mock
    private AccountRepository accountRepository;

    @Mock
    private MovementRepository movementRepository;

    @Mock
    private MessageProducerPort messageProducerPort;

    @Mock
    private IAccountMapperService mapperService;

    @InjectMocks
    private CreateMovementUseCase createMovementUseCase;

    private Account mockAccount;
    private MovementRequest depositRequest;
    private MovementRequest withdrawalRequest;
    private MovementResponse mockMovementResponse;

    @BeforeEach
    void setUp() {
        mockAccount = Account.builder()
                .id(1L)
                .number("585545")
                .initialBalance(new BigDecimal("1000.00"))
                .status(true)
                .build();

        depositRequest = new MovementRequest();
        depositRequest.setAccountNumber("585545");
        depositRequest.setType(MovementRequest.TypeEnum.DEPOSITO);
        depositRequest.setAmount(200.0);

        withdrawalRequest = new MovementRequest();
        withdrawalRequest.setAccountNumber("585545");
        withdrawalRequest.setType(MovementRequest.TypeEnum.RETIRO);
        withdrawalRequest.setAmount(1500.0); // Monto mayor al saldo

        mockMovementResponse = new MovementResponse();
        mockMovementResponse.setBalance(new BigDecimal("1200.00"));
        mockMovementResponse.setAccountNumber("585545");
        mockMovementResponse.setAmount(new BigDecimal("200.00"));
        mockMovementResponse.setType("DEPOSITO");
        mockMovementResponse.setInitialBalance(new BigDecimal("1000.00"));


    }

    @Test
    void shouldCreateDepositAndUpdateBalance() {
        // GIVEN
        when(accountRepository.findByNumber("585545")).thenReturn(Mono.just(mockAccount));
        when(accountRepository.updateBalance(anyLong(), any(BigDecimal.class))).thenReturn(Mono.empty());
        when(movementRepository.save(any(Movement.class))).thenReturn(Mono.just(new Movement()));
        when(mapperService.toMovementResponse(any(Movement.class))).thenReturn(mockMovementResponse);

        // WHEN
        var result = createMovementUseCase.execute(Mono.just(depositRequest));

        // THEN
        StepVerifier.create(result)
                .expectNextMatches(response -> {
                    //
                    return response.getBalance().compareTo(new BigDecimal("1200.00")) == 0 &&
                            response.getAccountNumber().equals("585545");
                })
                .verifyComplete();

        // Verificamos que se llamó al puerto de mensajería
        verify(messageProducerPort, times(1)).sendTransactionEvent(any());
    }

    @Test
    void shouldThrowExceptionWhenWithdrawalExceedsBalance() {
        // GIVEN
        when(accountRepository.findByNumber("585545")).thenReturn(Mono.just(mockAccount));

        // WHEN
        var result = createMovementUseCase.execute(Mono.just(withdrawalRequest));

        // THEN
        StepVerifier.create(result)
                .expectError(InsufficientBalanceException.class)
                .verify();

        // Verificar que NO se guardó nada ni se envió mensaje a Kafka
        verify(movementRepository, never()).save(any());
        verify(messageProducerPort, never()).sendTransactionEvent(any());
    }

}