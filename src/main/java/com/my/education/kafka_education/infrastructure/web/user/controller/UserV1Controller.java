package com.my.education.kafka_education.infrastructure.web.user.controller;

import com.my.education.kafka_education.infrastructure.web.user.dto.UserDto;
import com.my.education.kafka_education.infrastructure.web.user.facade.UserFacade;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/v1/users")
@AllArgsConstructor
public class UserV1Controller {

    private final UserFacade userFacade;

    @GetMapping
    public List<UserDto> getAll() {
        return userFacade.getAll();
    }
}
