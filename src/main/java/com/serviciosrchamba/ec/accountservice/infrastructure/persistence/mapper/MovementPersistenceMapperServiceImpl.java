package com.serviciosrchamba.ec.accountservice.infrastructure.persistence.mapper;

import com.serviciosrchamba.ec.accountservice.domain.model.Movement;
import com.serviciosrchamba.ec.accountservice.infrastructure.persistence.entity.MovementEntity;
import org.springframework.stereotype.Service;

@Service
public class MovementPersistenceMapperServiceImpl implements IMovementPersistenceMapperService {
    @Override
    public Movement toDomain(MovementEntity entity) {
        return MovementPersistenceMapper.INSTANCE.toDomain(entity);
    }

    @Override
    public MovementEntity toEntity(Movement domain) {
        return MovementPersistenceMapper.INSTANCE.toEntity(domain);
    }
}
