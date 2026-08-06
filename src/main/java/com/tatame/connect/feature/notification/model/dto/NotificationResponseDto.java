package com.tatame.connect.feature.notification.model.dto;

import com.tatame.connect.feature.notification.model.domain.NotificationTipoEnum;
import java.time.LocalDateTime;
import java.util.UUID;

public record NotificationResponseDto(
    UUID id,
    NotificationTipoEnum tipo,
    String payload,
    boolean lida,
    LocalDateTime criadoEm
) {
}
