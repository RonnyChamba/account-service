package com.serviciosrchamba.ec.accountservice.infrastructure.mapper;

import com.serviciosrchamba.ec.accountservice.domain.model.Account;
import com.serviciosrchamba.ec.accountservice.domain.model.Movement;
import com.serviciosrchamba.ec.accountservice.infrastructure.model.AccountRequest;
import com.serviciosrchamba.ec.accountservice.infrastructure.model.AccountResponse;
import com.serviciosrchamba.ec.accountservice.infrastructure.model.MovementResponse;
import com.serviciosrchamba.ec.accountservice.infrastructure.persistence.entity.AccountEntity;

public interface IAccountMapperService {

    Account toDomain(AccountRequest request);

    AccountEntity toEntity(Account request);

    AccountResponse toResponse(Account account);

    MovementResponse toMovementResponse(Movement movement);

}
