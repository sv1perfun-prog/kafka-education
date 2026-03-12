package com.my.education.kafka_education.infrastructure.web.user.facade;

import com.my.education.kafka_education.application.user.service.UserService;
import com.my.education.kafka_education.infrastructure.web.user.dto.UserDto;
import com.my.education.kafka_education.infrastructure.web.user.mapper.UserDtoMapper;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@AllArgsConstructor
public class UserFacade {

    private UserDtoMapper userDtoMapper;
    private UserService userService;

    public List<UserDto> getAll() {
        return userService.getAll()
                .stream()
                .map(userDtoMapper::toDto)
                .toList();
    }
}
