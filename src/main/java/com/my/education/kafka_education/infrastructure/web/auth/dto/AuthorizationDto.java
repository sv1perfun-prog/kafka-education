package com.my.education.kafka_education.infrastructure.web.auth.dto;

import jakarta.validation.constraints.NotBlank;

public record AuthorizationDto(
        @NotBlank(message = "Login is required")
        String login,
        @NotBlank(message = "Password is required")
        String password
) {
}
