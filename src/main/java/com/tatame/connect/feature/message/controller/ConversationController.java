package com.tatame.connect.feature.message.controller;

import com.tatame.connect.config.annotation.CurrentUserId;
import com.tatame.connect.feature.message.model.dto.ConversationResponseDto;
import com.tatame.connect.feature.message.model.dto.MessageResponseDto;
import com.tatame.connect.feature.message.model.dto.SendMessageRequestDto;
import com.tatame.connect.feature.message.model.dto.StartConversationRequestDto;
import com.tatame.connect.feature.message.service.ConversationService;
import jakarta.validation.Valid;
import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/tatame/conversations")
public class ConversationController {

    private final ConversationService conversationService;

    @PostMapping
    public ResponseEntity<ConversationResponseDto> start(
        @CurrentUserId UUID userId,
        @RequestBody @Valid StartConversationRequestDto request
    ) {
        return ResponseEntity.ok(
            conversationService.start(userId, request.getParticipanteBId())
        );
    }

    @GetMapping
    public ResponseEntity<List<ConversationResponseDto>> getMine(@CurrentUserId UUID userId) {
        return ResponseEntity.ok(conversationService.getMine(userId));
    }

    @PostMapping("/{id}/messages")
    public ResponseEntity<MessageResponseDto> sendMessage(
        @CurrentUserId UUID userId,
        @PathVariable UUID id,
        @RequestBody @Valid SendMessageRequestDto request
    ) {
        return ResponseEntity.ok(
            conversationService.sendMessage(userId, id, request.getCorpo())
        );
    }

    @GetMapping("/{id}/messages")
    public ResponseEntity<Page<MessageResponseDto>> getMessages(
        @CurrentUserId UUID userId,
        @PathVariable UUID id,
        Pageable pageable
    ) {
        return ResponseEntity.ok(conversationService.getMessages(userId, id, pageable));
    }
}
