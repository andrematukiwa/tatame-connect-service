package com.tatame.connect.feature.message.service;

import com.tatame.connect.feature.message.model.dto.ConversationResponseDto;
import com.tatame.connect.feature.message.model.dto.MessageResponseDto;
import java.util.List;
import java.util.UUID;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ConversationService {

    ConversationResponseDto start(UUID currentUserId, UUID participanteBId);

    List<ConversationResponseDto> getMine(UUID currentUserId);

    MessageResponseDto sendMessage(UUID currentUserId, UUID conversationId, String corpo);

    Page<MessageResponseDto> getMessages(
        UUID currentUserId,
        UUID conversationId,
        Pageable pageable
    );
}
