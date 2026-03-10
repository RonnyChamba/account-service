package com.serviciosrchamba.ec.accountservice.infrastructure.persistence.mapper;

import com.serviciosrchamba.ec.accountservice.domain.model.Account;
import com.serviciosrchamba.ec.accountservice.infrastructure.persistence.entity.AccountEntity;
import org.springframework.stereotype.Service;

@Service
public class AccountPersistenceMapperServiceImpl implements IAccountPersistenceMapperService {
    @Override
    public Account toDomain(AccountEntity entity) {
        return AccountPersistenceMapper.INSTANCE.toDomain(entity);
    }

    @Override
    public AccountEntity toEntity(Account domain) {
        return AccountPersistenceMapper.INSTANCE.toEntity(domain);
    }
}
