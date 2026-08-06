package com.tatame.connect.feature.notification.controller;

import com.tatame.connect.config.annotation.CurrentUserId;
import com.tatame.connect.feature.notification.model.dto.NotificationResponseDto;
import com.tatame.connect.feature.notification.service.NotificationService;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/tatame/notifications")
public class NotificationController {

    private final NotificationService notificationService;

    @GetMapping
    public ResponseEntity<Page<NotificationResponseDto>> getMine(
        @CurrentUserId UUID userId,
        Pageable pageable
    ) {
        return ResponseEntity.ok(notificationService.getMine(userId, pageable));
    }

    @PatchMapping("/{id}/read")
    public ResponseEntity<NotificationResponseDto> markAsRead(
        @CurrentUserId UUID userId,
        @PathVariable UUID id
    ) {
        return ResponseEntity.ok(notificationService.markAsRead(userId, id));
    }
}
