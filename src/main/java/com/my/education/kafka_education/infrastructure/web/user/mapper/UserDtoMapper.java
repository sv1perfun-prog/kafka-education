package com.my.education.kafka_education.infrastructure.web.user.mapper;

import com.my.education.kafka_education.domain.user.model.User;
import com.my.education.kafka_education.infrastructure.web.user.dto.UserDto;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserDtoMapper {

    UserDto toDto(User user);
}
