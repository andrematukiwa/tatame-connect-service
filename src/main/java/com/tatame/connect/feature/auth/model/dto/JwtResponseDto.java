package com.tatame.connect.feature.auth.model.dto;

import com.tatame.connect.feature.user.model.domain.PlanoEnum;
import com.tatame.connect.feature.user.model.domain.TipoUsuarioEnum;
import java.util.UUID;

public record JwtResponseDto(
    String token,
    UUID userId,
    TipoUsuarioEnum tipo,
    PlanoEnum plano
) {
}
