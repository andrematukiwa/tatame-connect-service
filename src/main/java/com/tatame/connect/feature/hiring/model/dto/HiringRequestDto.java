package com.tatame.connect.feature.hiring.model.dto;

import jakarta.validation.constraints.NotNull;
import java.util.UUID;
import lombok.Data;

@Data
public class HiringRequestDto {

    @NotNull
    private UUID vagaId;

    @NotNull
    private UUID professorId;
}
