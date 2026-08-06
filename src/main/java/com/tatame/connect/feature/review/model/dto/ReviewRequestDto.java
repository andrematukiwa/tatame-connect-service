package com.tatame.connect.feature.review.model.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import java.util.UUID;
import lombok.Data;

@Data
public class ReviewRequestDto {

    @NotNull
    private UUID hiringId;

    @NotNull
    @Min(1)
    @Max(5)
    private Integer nota;

    private String comentario;
}
