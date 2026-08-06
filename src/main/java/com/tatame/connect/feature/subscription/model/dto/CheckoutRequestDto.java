package com.tatame.connect.feature.subscription.model.dto;

import com.tatame.connect.feature.user.model.domain.PlanoEnum;
import jakarta.validation.constraints.NotNull;

public record CheckoutRequestDto(@NotNull PlanoEnum plano) {
}
