package com.tatame.connect.feature.message.model.dto;

import jakarta.validation.constraints.NotNull;
import java.util.UUID;
import lombok.Data;

@Data
public class StartConversationRequestDto {

    @NotNull
    private UUID participanteBId;
}
