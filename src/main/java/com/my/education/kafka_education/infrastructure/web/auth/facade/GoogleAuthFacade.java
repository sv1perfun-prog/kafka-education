package com.my.education.kafka_education.infrastructure.web.auth.facade;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.my.education.kafka_education.application.auth.commnad.AuthTokens;
import com.my.education.kafka_education.application.auth.service.AuthService;
import com.my.education.kafka_education.application.user.service.UserService;
import com.my.education.kafka_education.infrastructure.web.auth.dto.GoogleAuthorizationUrlResponseDto;
import com.my.education.kafka_education.infrastructure.web.auth.dto.TokenResponseDto;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.security.oauth2.client.registration.ClientRegistration;
import org.springframework.security.oauth2.client.registration.ClientRegistrationRepository;
import org.springframework.stereotype.Component;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestClient;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.util.UriComponentsBuilder;

import java.time.Duration;
import java.time.Instant;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

import static org.springframework.http.HttpStatus.BAD_REQUEST;
import static org.springframework.http.HttpStatus.UNAUTHORIZED;

@Component
@RequiredArgsConstructor
public class GoogleAuthFacade {

    private final AuthService authService;
    private final UserService userService;
    private final ClientRegistrationRepository clientRegistrationRepository;

    public GoogleAuthorizationUrlResponseDto authorizationUrl() {
        final ClientRegistration googleClient = googleClientRegistration();
        final String state = UUID.randomUUID().toString();

        final String scopes = googleClient.getScopes().stream().collect(Collectors.joining(" "));
        final String authorizationUrl = UriComponentsBuilder
                .fromUriString(googleClient.getProviderDetails().getAuthorizationUri())
                .queryParam("response_type", "code")
                .queryParam("client_id", googleClient.getClientId())
                .queryParam("redirect_uri", "https://eojs400ruyuj3tn.m.pipedream.net")
                .queryParam("scope", scopes)
                .queryParam("state", state)
                .build()
                .encode()
                .toUriString();

        return new GoogleAuthorizationUrlResponseDto(authorizationUrl, state);
    }

    public TokenResponseDto callback(final String code, final String state, final String error) {
        if (error != null && !error.isBlank()) {
            throw new ResponseStatusException(BAD_REQUEST, "Google authorization failed: " + error);
        }
        if (code == null || code.isBlank()) {
            throw new ResponseStatusException(BAD_REQUEST, "Missing authorization code");
        }
        validateState(state);

        final ClientRegistration googleClient = googleClientRegistration();
        final GoogleTokenResponse tokenResponse = exchangeCodeForToken(code, googleClient);
        final GoogleUserInfoResponse userInfo = fetchGoogleUserInfo(tokenResponse.accessToken(), googleClient);

        if (userInfo.email() == null || userInfo.email().isBlank()) {
            throw new ResponseStatusException(UNAUTHORIZED, "Google account email is missing");
        }
        if (!Boolean.TRUE.equals(userInfo.emailVerified())) {
            throw new ResponseStatusException(UNAUTHORIZED, "Google account email is not verified");
        }

        userService.findOrCreateGoogleUser(userInfo.email(), userInfo.name());
        final AuthTokens authTokens = authService.register(userInfo.email());
        return new TokenResponseDto(authTokens.accessToken(), authTokens.refreshToken());
    }

    private GoogleTokenResponse exchangeCodeForToken(final String code, final ClientRegistration googleClient) {
        final MultiValueMap<String, String> form = new LinkedMultiValueMap<>();
        form.add("grant_type", "authorization_code");
        form.add("code", code);
        form.add("redirect_uri", googleClient.getRedirectUri());
        form.add("client_id", googleClient.getClientId());
        form.add("client_secret", googleClient.getClientSecret());

        final GoogleTokenResponse tokenResponse = RestClient.create()
                .post()
                .uri(googleClient.getProviderDetails().getTokenUri())
                .contentType(MediaType.APPLICATION_FORM_URLENCODED)
                .body(form)
                .retrieve()
                .body(GoogleTokenResponse.class);

        if (tokenResponse == null || tokenResponse.accessToken() == null || tokenResponse.accessToken().isBlank()) {
            throw new ResponseStatusException(UNAUTHORIZED, "Google token exchange failed");
        }
        return tokenResponse;
    }

    private GoogleUserInfoResponse fetchGoogleUserInfo(final String accessToken, final ClientRegistration googleClient) {
        final GoogleUserInfoResponse userInfo = RestClient.create()
                .get()
                .uri(googleClient.getProviderDetails().getUserInfoEndpoint().getUri())
                .headers(headers -> headers.setBearerAuth(accessToken))
                .retrieve()
                .body(GoogleUserInfoResponse.class);

        if (userInfo == null) {
            throw new ResponseStatusException(UNAUTHORIZED, "Google userinfo request failed");
        }
        return userInfo;
    }

    private void validateState(final String state) {
        if (state == null || state.isBlank()) {
            throw new ResponseStatusException(BAD_REQUEST, "Missing state");
        }
    }

    private ClientRegistration googleClientRegistration() {
        final ClientRegistration googleClient = clientRegistrationRepository.findByRegistrationId("google");
        if (googleClient == null) {
            throw new ResponseStatusException(BAD_REQUEST, "Google OAuth2 client is not configured");
        }
        return googleClient;
    }

    private record GoogleTokenResponse(
            @JsonProperty("access_token")
            String accessToken
    ) {
    }

    private record GoogleUserInfoResponse(
            String email,
            String name,
            @JsonProperty("email_verified")
            Boolean emailVerified
    ) {
    }
}
