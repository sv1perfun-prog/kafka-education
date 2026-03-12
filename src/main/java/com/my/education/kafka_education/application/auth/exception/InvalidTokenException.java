package com.my.education.kafka_education.application.auth.exception;

public class InvalidTokenException extends RuntimeException {

    public InvalidTokenException() {
        super("Invalid refresh token");
    }
}
