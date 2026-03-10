package com.serviciosrchamba.ec.accountservice.infrastructure.persistence.mapper;

import com.serviciosrchamba.ec.accountservice.domain.model.Movement;
import com.serviciosrchamba.ec.accountservice.infrastructure.persistence.entity.MovementEntity;

public interface IMovementPersistenceMapperService {

    Movement toDomain(MovementEntity entity);

    MovementEntity toEntity(Movement domain);
}
