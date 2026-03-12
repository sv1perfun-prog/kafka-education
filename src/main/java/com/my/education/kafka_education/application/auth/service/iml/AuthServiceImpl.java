package com.my.education.kafka_education.application.auth.service.iml;

import com.my.education.kafka_education.application.auth.commnad.AuthTokens;
import com.my.education.kafka_education.application.auth.exception.InvalidTokenException;
import com.my.education.kafka_education.application.auth.port.out.CredentialsAuthenticator;
import com.my.education.kafka_education.application.auth.port.out.TokenService;
import com.my.education.kafka_education.application.auth.service.AuthService;
import com.my.education.kafka_education.application.user.service.UserService;
import com.my.education.kafka_education.domain.user.model.User;

import java.util.List;

public class AuthServiceImpl implements AuthService {

    private final UserService userService;
    private final CredentialsAuthenticator credentialsAuthenticator;
    private final TokenService tokenService;

    public AuthServiceImpl(final UserService userService,
                           final CredentialsAuthenticator credentialsAuthenticator,
                           final TokenService tokenService) {
        this.userService = userService;
        this.credentialsAuthenticator = credentialsAuthenticator;
        this.tokenService = tokenService;
    }

    @Override
    public AuthTokens login(final String username, final String password) {
        credentialsAuthenticator.authenticate(username, password);
        final User user = userService.getByEmail(username);
        return issueTokens(user);
    }

    @Override
    public AuthTokens register(final String username) {
        final User user = userService.getByEmail(username);
        return issueTokens(user);
    }

    @Override
    public AuthTokens refresh(final String refreshToken) {
        try {
            final String username = tokenService.extractUsername(refreshToken);
            final User user = userService.getByEmail(username);
            if (!tokenService.validateRefreshToken(refreshToken, user.getEmail())) {
                throw new InvalidTokenException();
            }
            return issueTokens(user);
        } catch (final RuntimeException ex) {
            if (ex instanceof InvalidTokenException invalidTokenException) {
                throw invalidTokenException;
            }
            throw new InvalidTokenException();
        }
    }

    private AuthTokens issueTokens(final User user) {
        final List<String> roles = List.of(user.getRole().name());
        final String accessToken = tokenService.generateAccessToken(user.getEmail(), roles);
        final String refreshToken = tokenService.generateRefreshToken(user.getEmail());
        return new AuthTokens(accessToken, refreshToken);
    }
}
