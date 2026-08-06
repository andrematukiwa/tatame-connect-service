package com.tatame.connect.feature.auth.service;

import com.tatame.connect.feature.user.model.domain.TipoUsuarioEnum;
import com.tatame.connect.feature.user.repository.entity.UserEntity;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Date;
import java.util.UUID;
import javax.crypto.SecretKey;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

/**
 * Geração e validação de JWT próprio (HS256), sem Keycloak.
 */
@Service
public class JwtService {

    private static final String CLAIM_TIPO = "tipo";

    private final SecretKey signingKey;
    private final long expirationMinutes;

    public JwtService(
        @Value("${tatame.jwt.secret}") String secret,
        @Value("${tatame.jwt.expiration-minutes:1440}") long expirationMinutes
    ) {
        this.signingKey = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
        this.expirationMinutes = expirationMinutes;
    }

    public String generateToken(UserEntity user) {
        Instant now = Instant.now();
        Instant expiration = now.plus(expirationMinutes, ChronoUnit.MINUTES);

        return Jwts
            .builder()
            .subject(user.getId().toString())
            .claim(CLAIM_TIPO, user.getTipo().name())
            .issuedAt(Date.from(now))
            .expiration(Date.from(expiration))
            .signWith(signingKey)
            .compact();
    }

    public UUID extractUserId(String token) {
        return UUID.fromString(parseClaims(token).getSubject());
    }

    public TipoUsuarioEnum extractTipo(String token) {
        return TipoUsuarioEnum.valueOf(parseClaims(token).get(CLAIM_TIPO, String.class));
    }

    public boolean isValid(String token) {
        try {
            parseClaims(token);
            return true;
        } catch (RuntimeException ex) {
            return false;
        }
    }

    private Claims parseClaims(String token) {
        return Jwts.parser().verifyWith(signingKey).build().parseSignedClaims(token).getPayload();
    }
}
