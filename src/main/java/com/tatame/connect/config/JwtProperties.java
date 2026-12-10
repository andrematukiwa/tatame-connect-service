package com.tatame.connect.config;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;
import org.springframework.validation.annotation.Validated;

@Getter
@Setter
@Validated
@Configuration
@ConfigurationProperties(prefix = "jwt")
public class JwtProperties {

    /**
     * Segredo usado para assinar o token (HMAC-SHA). Nunca versionar o valor real.
     * Validado na subida: sem JWT_SECRET (ou curto demais para HS256) a aplicação não inicia.
     */
    @NotBlank(message = "JWT_SECRET precisa ser definido")
    @Size(min = 32, message = "JWT_SECRET precisa ter ao menos 32 caracteres")
    private String secret;

    private long expirationMinutes = 60 * 24 * 7;
}
