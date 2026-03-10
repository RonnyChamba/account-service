package com.serviciosrchamba.ec.accountservice.infrastructure.api;

import com.serviciosrchamba.ec.accountservice.application.usecase.movement.CreateMovementUseCase;
import com.serviciosrchamba.ec.accountservice.infrastructure.model.MovementRequest;
import com.serviciosrchamba.ec.accountservice.infrastructure.model.MovementResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

@RestController
@RequiredArgsConstructor
public class MovementController implements MovementApi {

    private final CreateMovementUseCase createMovementUseCase;

    @Override
    public Mono<ResponseEntity<MovementResponse>> createMovement(Mono<MovementRequest> movementRequest, ServerWebExchange exchange) {
        return createMovementUseCase.execute(movementRequest)
                .map(response -> ResponseEntity.status(HttpStatus.CREATED).body(response));
    }
}
