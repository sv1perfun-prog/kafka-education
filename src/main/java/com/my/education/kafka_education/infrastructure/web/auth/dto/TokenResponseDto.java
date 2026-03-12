package com.my.education.kafka_education.infrastructure.web.auth.dto;

public record TokenResponseDto(
        String accessToken,
        String refreshToken
) {
}
