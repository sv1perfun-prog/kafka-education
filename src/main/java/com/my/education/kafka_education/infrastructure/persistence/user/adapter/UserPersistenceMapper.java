package com.my.education.kafka_education.infrastructure.persistence.user.adapter;

import com.my.education.kafka_education.domain.user.model.User;
import com.my.education.kafka_education.infrastructure.persistence.user.entity.UserEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserPersistenceMapper {
    User toUser(UserEntity userEntity);

    UserEntity toUserEntity(User user);
}
