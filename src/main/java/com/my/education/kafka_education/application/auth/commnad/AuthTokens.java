package com.my.education.kafka_education.application.auth.commnad;

public record AuthTokens(
        String accessToken,
        String refreshToken
) {
}
