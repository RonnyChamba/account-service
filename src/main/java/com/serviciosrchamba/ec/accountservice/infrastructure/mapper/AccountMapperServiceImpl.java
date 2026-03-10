package com.serviciosrchamba.ec.accountservice.infrastructure.mapper;

import com.serviciosrchamba.ec.accountservice.domain.model.Account;
import com.serviciosrchamba.ec.accountservice.domain.model.Movement;
import com.serviciosrchamba.ec.accountservice.infrastructure.model.AccountRequest;
import com.serviciosrchamba.ec.accountservice.infrastructure.model.AccountResponse;
import com.serviciosrchamba.ec.accountservice.infrastructure.model.MovementResponse;
import com.serviciosrchamba.ec.accountservice.infrastructure.persistence.entity.AccountEntity;
import org.springframework.stereotype.Component;

@Component
public class AccountMapperServiceImpl implements IAccountMapperService {
    @Override
    public Account toDomain(AccountRequest request) {
        return AccountMapper.INSTANCE.toDomain(request);
    }

    @Override
    public AccountEntity toEntity(Account request) {
        return AccountMapper.INSTANCE.toEntity(request);
    }

    @Override
    public AccountResponse toResponse(Account account) {
        return AccountMapper.INSTANCE.toResponse(account);
    }

    @Override
    public MovementResponse toMovementResponse(Movement movement) {
        return AccountMapper.INSTANCE.toMovementResponse(movement);
    }
}
