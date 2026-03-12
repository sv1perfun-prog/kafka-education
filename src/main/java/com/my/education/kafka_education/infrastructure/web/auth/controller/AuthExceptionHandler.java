package com.my.education.kafka_education.infrastructure.web.auth.controller;

import com.my.education.kafka_education.application.auth.exception.InvalidCredentialsException;
import com.my.education.kafka_education.application.auth.exception.InvalidTokenException;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class AuthExceptionHandler {

    @ResponseStatus(HttpStatus.UNAUTHORIZED)
    @ExceptionHandler({InvalidCredentialsException.class, InvalidTokenException.class})
    public String handleUnauthorizedAuthException(final RuntimeException exception) {
        return exception.getMessage();
    }
}
