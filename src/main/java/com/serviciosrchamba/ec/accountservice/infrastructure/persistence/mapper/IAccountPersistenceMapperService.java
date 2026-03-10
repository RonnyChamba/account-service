package com.serviciosrchamba.ec.accountservice.infrastructure.persistence.mapper;

import com.serviciosrchamba.ec.accountservice.domain.model.Account;
import com.serviciosrchamba.ec.accountservice.infrastructure.persistence.entity.AccountEntity;

public interface IAccountPersistenceMapperService {

    Account toDomain(AccountEntity entity);

    AccountEntity toEntity(Account domain);
}
