package com.my.education.kafka_education.application.auth.service;

import com.my.education.kafka_education.application.auth.commnad.AuthTokens;

public interface AuthService {

    AuthTokens login(String username, String password);

    AuthTokens register(String username);

    AuthTokens refresh(String refreshToken);
}
