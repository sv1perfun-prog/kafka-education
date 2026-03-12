package com.my.education.kafka_education.infrastructure.web.user.dto;

import com.my.education.kafka_education.domain.user.enumeration.UserGender;

import java.time.Instant;

public record UserDto(
        long id,
        String name,
        short age,
        UserGender gender,
        String email,
        String password,
        Instant createdAt,
        Instant updatedAt
) { }
