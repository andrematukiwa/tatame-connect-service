package com.tatame.connect.feature.vaga.model.dto;

import com.tatame.connect.feature.vaga.model.domain.StatusVagaEnum;
import jakarta.validation.constraints.NotNull;

public record VagaStatusUpdateDto(@NotNull StatusVagaEnum status) {
}
