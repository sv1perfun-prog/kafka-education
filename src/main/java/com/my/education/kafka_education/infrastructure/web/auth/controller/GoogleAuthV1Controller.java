package com.my.education.kafka_education.infrastructure.web.auth.controller;

import com.my.education.kafka_education.infrastructure.web.auth.dto.GoogleAuthorizationUrlResponseDto;
import com.my.education.kafka_education.infrastructure.web.auth.dto.TokenResponseDto;
import com.my.education.kafka_education.infrastructure.web.auth.facade.GoogleAuthFacade;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RequiredArgsConstructor
@RestController
@RequestMapping("/v1/oauth2/google")
public class GoogleAuthV1Controller {

    private final GoogleAuthFacade googleAuthFacade;

    @GetMapping("/authorization-url")
    public GoogleAuthorizationUrlResponseDto authorizationUrl() {
        return googleAuthFacade.authorizationUrl();
    }

    @GetMapping("/callback")
    public TokenResponseDto callback(@RequestParam(value = "code", required = false) final String code,
                                     @RequestParam(value = "state", required = false) final String state,
                                     @RequestParam(value = "error", required = false) final String error) {
        return googleAuthFacade.callback(code, state, error);
    }
}
