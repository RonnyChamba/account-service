package com.serviciosrchamba.ec.accountservice.infrastructure.mapper;

import com.serviciosrchamba.ec.accountservice.domain.model.Account;
import com.serviciosrchamba.ec.accountservice.domain.model.Movement;
import com.serviciosrchamba.ec.accountservice.infrastructure.model.AccountRequest;
import com.serviciosrchamba.ec.accountservice.infrastructure.model.AccountResponse;
import com.serviciosrchamba.ec.accountservice.infrastructure.model.MovementResponse;
import com.serviciosrchamba.ec.accountservice.infrastructure.persistence.entity.AccountEntity;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface AccountMapper {
    AccountMapper INSTANCE = Mappers.getMapper(AccountMapper.class);

    Account toDomain(AccountRequest request);

    AccountEntity toEntity(Account request);

    AccountResponse toResponse(Account account);

    MovementResponse toMovementResponse(Movement movement);

}
