package com.serviciosrchamba.ec.accountservice.application.usecase.movement;

import com.serviciosrchamba.ec.accountservice.domain.exception.InsufficientBalanceException;
import com.serviciosrchamba.ec.accountservice.domain.exception.ResourceNotFoundException;
import com.serviciosrchamba.ec.accountservice.domain.model.Movement;
import com.serviciosrchamba.ec.accountservice.domain.repository.AccountRepository;
import com.serviciosrchamba.ec.accountservice.domain.repository.MessageProducerPort;
import com.serviciosrchamba.ec.accountservice.domain.repository.MovementRepository;
import com.serviciosrchamba.ec.accountservice.infrastructure.client.dto.TransactionEvent;
import com.serviciosrchamba.ec.accountservice.infrastructure.mapper.IAccountMapperService;
import com.serviciosrchamba.ec.accountservice.infrastructure.model.MovementRequest;
import com.serviciosrchamba.ec.accountservice.infrastructure.model.MovementResponse;
import lombok.RequiredArgsConstructor;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class CreateMovementUseCase {

    private static final Logger LOGGER = LogManager.getLogger(CreateMovementUseCase.class);

    private final AccountRepository accountRepository;
    private final MovementRepository movementRepository;
    private final IAccountMapperService mapperService;
    private final MessageProducerPort messageProducerPort;

    public Mono<MovementResponse> execute(Mono<MovementRequest> request) {

        LOGGER.info("Executing CreateMovementUseCase with request: {}", request);
        return request.flatMap(req ->
                accountRepository.findByNumber(req.getAccountNumber())
                        .switchIfEmpty(Mono.error(new ResourceNotFoundException("Cuenta no encontrada: " + req.getAccountNumber())))
                        .flatMap(account -> {

                            var amount = BigDecimal.valueOf(req.getAmount());

                            // Si es RETIRO, nos aseguramos que el monto sea negativo para el registro
                            if ("RETIRO".equalsIgnoreCase(req.getType().toString())) {
                                if (amount.compareTo(BigDecimal.ZERO) > 0) {
                                    amount = amount.negate();
                                }
                            }

                            BigDecimal initialBalance = account.getInitialBalance();
                            BigDecimal newBalance = initialBalance.add(amount);

                            // VALIDACION DE SALDO: newBalance no puede ser menor a cero
                            if (newBalance.compareTo(BigDecimal.ZERO) < 0) {
                                return Mono.error(new InsufficientBalanceException("Saldo no disponible"));
                            }

                            // Crear el objeto de dominio del movimiento
                            Movement movement = Movement.builder()
                                    .type(req.getType().toString())
                                    .initialBalance(account.getInitialBalance())
                                    .amount(amount)
                                    .balance(newBalance)
                                    .accountId(account.getId())
                                    .build();

                            // Actualizar el saldo en la cuenta
                            account.setInitialBalance(newBalance);

                            // Guardar cuenta y luego movimiento
                            return accountRepository.updateBalance(account.getId(), account.getInitialBalance())
                                    .then(movementRepository.save(movement))
                                    .doOnSuccess(savedMov -> {
                                        // Disparamos el evento al terminar con éxito
                                        assert savedMov != null;
                                        TransactionEvent event = new TransactionEvent(
                                                account.getNumber(),
                                                savedMov.getType(),
                                                savedMov.getAmount(),
                                                savedMov.getBalance(),
                                                account.getCustomerId()
                                        );
                                        messageProducerPort.sendTransactionEvent(event);
                                    })
                                    .map(savedMovement -> {
                                        var resp = mapperService.toMovementResponse(savedMovement);
                                        resp.setAccountNumber(account.getNumber());
                                        return resp;
                                    });
                        })
        );
    }
}
