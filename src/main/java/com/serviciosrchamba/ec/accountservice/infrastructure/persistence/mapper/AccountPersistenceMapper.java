package com.serviciosrchamba.ec.accountservice.infrastructure.persistence.mapper;

import com.serviciosrchamba.ec.accountservice.domain.model.Account;
import com.serviciosrchamba.ec.accountservice.infrastructure.persistence.entity.AccountEntity;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface AccountPersistenceMapper {
    AccountPersistenceMapper INSTANCE = Mappers.getMapper(AccountPersistenceMapper.class);

    Account toDomain(AccountEntity entity);

    AccountEntity toEntity(Account domain);
}
