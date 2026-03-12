package com.my.education.kafka_education.infrastructure.security.crypto;

import com.my.education.kafka_education.application.auth.port.out.PasswordHasher;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class BCryptPasswordHasherAdapter implements PasswordHasher {

    private final PasswordEncoder passwordEncoder;

    @Override
    public String hash(final String rawPassword) {
        return passwordEncoder.encode(rawPassword);
    }
}
