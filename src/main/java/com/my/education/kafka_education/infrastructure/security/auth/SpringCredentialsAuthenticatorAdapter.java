package com.my.education.kafka_education.infrastructure.security.auth;

import com.my.education.kafka_education.application.auth.exception.InvalidCredentialsException;
import com.my.education.kafka_education.application.auth.port.out.CredentialsAuthenticator;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class SpringCredentialsAuthenticatorAdapter implements CredentialsAuthenticator {

    private final AuthenticationManager authenticationManager;

    @Override
    public void authenticate(final String username, final String password) {
        try {
            authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(username, password));
        } catch (final BadCredentialsException ex) {
            throw new InvalidCredentialsException();
        }
    }
}
