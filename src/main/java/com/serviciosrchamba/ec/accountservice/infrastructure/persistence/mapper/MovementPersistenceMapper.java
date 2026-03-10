package com.serviciosrchamba.ec.accountservice.infrastructure.persistence.mapper;

import com.serviciosrchamba.ec.accountservice.domain.model.Movement;
import com.serviciosrchamba.ec.accountservice.infrastructure.persistence.entity.MovementEntity;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface MovementPersistenceMapper {

    MovementPersistenceMapper INSTANCE = Mappers.getMapper(MovementPersistenceMapper.class);

    Movement toDomain(MovementEntity entity);

    MovementEntity toEntity(Movement domain);

}
