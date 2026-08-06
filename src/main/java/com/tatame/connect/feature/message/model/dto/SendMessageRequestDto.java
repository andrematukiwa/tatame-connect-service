package com.tatame.connect.feature.message.model.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class SendMessageRequestDto {

    @NotBlank
    private String corpo;
}
