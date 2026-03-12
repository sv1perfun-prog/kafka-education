package com.my.education.kafka_education.application.exeption;

public class UserNotFoundException extends RuntimeException {

    public UserNotFoundException(final String email) {
        super("User not found with email: " + email);
    }
}
