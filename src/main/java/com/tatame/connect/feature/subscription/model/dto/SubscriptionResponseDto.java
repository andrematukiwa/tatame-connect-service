package com.tatame.connect.feature.subscription.model.dto;

import com.tatame.connect.feature.subscription.model.domain.SubscriptionStatusEnum;
import com.tatame.connect.feature.user.model.domain.PlanoEnum;
import java.time.LocalDate;
import java.util.UUID;

public record SubscriptionResponseDto(
    UUID id,
    UUID userId,
    PlanoEnum plano,
    SubscriptionStatusEnum status,
    LocalDate proximaCobranca
) {
}
