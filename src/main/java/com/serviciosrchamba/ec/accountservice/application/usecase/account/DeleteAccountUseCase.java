package com.serviciosrchamba.ec.accountservice.application.usecase.account;

import com.serviciosrchamba.ec.accountservice.domain.exception.ResourceNotFoundException;
import com.serviciosrchamba.ec.accountservice.domain.repository.AccountRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class DeleteAccountUseCase {

    private final AccountRepository repository;

    public Mono<Void> execute(Long id) {
        return repository.existsById(id)
                .flatMap(exists -> {
                    if (!exists) {
                        return Mono.error(new ResourceNotFoundException("No se puede eliminar: La cuenta con ID " + id + " no existe."));
                    }
                    return repository.deleteLogical(id);
                });
    }
}
