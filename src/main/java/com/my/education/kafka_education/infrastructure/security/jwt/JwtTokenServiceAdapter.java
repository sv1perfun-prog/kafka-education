package com.my.education.kafka_education.infrastructure.security.jwt;

import com.my.education.kafka_education.application.auth.port.out.TokenService;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.time.Duration;
import java.time.Instant;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.function.Function;

@Component
public class JwtTokenServiceAdapter implements TokenService {

    @Value("${jwt.secret.key}")
    private String secretKeyBase64;

    @Value("${jwt.access-token.ttl:PT15M}")
    private Duration accessTokenTtl;

    @Value("${jwt.refresh-token.ttl:P7D}")
    private Duration refreshTokenTtl;

    @Override
    public String generateAccessToken(final String username, final List<String> roles) {
        final Map<String, Object> claims = new HashMap<>();
        claims.put("roles", roles);
        claims.put("token_type", "access");
        return generateToken(claims, username, accessTokenTtl);
    }

    @Override
    public String generateRefreshToken(final String username) {
        final Map<String, Object> claims = new HashMap<>();
        claims.put("token_type", "refresh");
        claims.put("jti", UUID.randomUUID().toString());
        return generateToken(claims, username, refreshTokenTtl);
    }

    @Override
    public boolean validateAccessToken(final String token, final String expectedUsername) {
        return validateTokenWithType(token, expectedUsername, "access");
    }

    @Override
    public boolean validateRefreshToken(final String token, final String expectedUsername) {
        return validateTokenWithType(token, expectedUsername, "refresh");
    }

    @Override
    public String extractUsername(final String token) {
        return extractClaim(token, Claims::getSubject);
    }

    @Override
    public List<String> extractRoles(final String token) {
        final Claims claims = extractAllClaims(token);
        final List<?> roles = claims.get("roles", List.class);
        if (roles == null) {
            return List.of();
        }
        return roles.stream().map(String::valueOf).toList();
    }

    private String generateToken(final Map<String, Object> claims,
                                 final String username,
                                 final Duration ttl) {
        final Instant now = Instant.now();
        final Instant exp = now.plus(ttl);

        return Jwts.builder()
                .claims(claims)
                .subject(username)
                .issuedAt(Date.from(now))
                .expiration(Date.from(exp))
                .signWith(getSigningKey(), Jwts.SIG.HS256)
                .compact();
    }

    private boolean validateTokenWithType(final String token,
                                          final String expectedUsername,
                                          final String expectedType) {
        try {
            final Claims claims = extractAllClaims(token);
            final String username = claims.getSubject();
            final String tokenType = claims.get("token_type", String.class);
            return expectedUsername.equals(username)
                    && expectedType.equals(tokenType)
                    && !claims.getExpiration().before(new Date());
        } catch (final RuntimeException ex) {
            return false;
        }
    }

    private <T> T extractClaim(final String token, final Function<Claims, T> claimsResolver) {
        final Claims claims = extractAllClaims(token);
        return claimsResolver.apply(claims);
    }

    private Claims extractAllClaims(final String token) {
        return Jwts.parser()
                .verifyWith(getSigningKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    private SecretKey getSigningKey() {
        final byte[] keyBytes = Decoders.BASE64.decode(secretKeyBase64);
        return Keys.hmacShaKeyFor(keyBytes);
    }
}
