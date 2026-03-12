package com.my.education.kafka_education.infrastructure.web.auth.controller;

import com.my.education.kafka_education.application.auth.service.AuthService;
import com.my.education.kafka_education.application.auth.commnad.AuthTokens;
import com.my.education.kafka_education.infrastructure.web.auth.dto.AuthorizationDto;
import com.my.education.kafka_education.infrastructure.web.auth.dto.RefreshTokenRequestDto;
import com.my.education.kafka_education.infrastructure.web.auth.dto.RegistrationDto;
import com.my.education.kafka_education.infrastructure.web.auth.dto.TokenResponseDto;
import com.my.education.kafka_education.application.user.service.UserService;
import com.my.education.kafka_education.domain.user.model.User;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@AllArgsConstructor
@RestController
@RequestMapping("/v1/auth")
public class AuthV1Controller {

    private final AuthService authService;
    private final UserService userService;

    @PutMapping("/login")
    public TokenResponseDto login(@Valid @RequestBody final AuthorizationDto authorizationDto) {
        final AuthTokens tokens = authService.login(authorizationDto.login(), authorizationDto.password());
        return new TokenResponseDto(tokens.accessToken(), tokens.refreshToken());
    }

    @PostMapping("/registration")
    public TokenResponseDto registration(@Valid @RequestBody final RegistrationDto registrationDto) {
        final User user = userService.createUser(registrationDto.email(), registrationDto.password());
        final AuthTokens tokens = authService.register(user.getEmail());
        return new TokenResponseDto(tokens.accessToken(), tokens.refreshToken());
    }

    @PostMapping("/refresh")
    public TokenResponseDto refresh(@Valid @RequestBody final RefreshTokenRequestDto refreshTokenRequestDto) {
        final AuthTokens tokens = authService.refresh(refreshTokenRequestDto.refreshToken());
        return new TokenResponseDto(tokens.accessToken(), tokens.refreshToken());
    }
}
