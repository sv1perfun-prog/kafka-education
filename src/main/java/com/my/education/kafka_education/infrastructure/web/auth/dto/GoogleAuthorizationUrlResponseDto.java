package com.my.education.kafka_education.infrastructure.web.auth.dto;

public record GoogleAuthorizationUrlResponseDto(
        String authorizationUrl,
        String state
) {
}
