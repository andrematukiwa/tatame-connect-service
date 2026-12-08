package com.tatame.connect.feature.hiring.controller;

import com.tatame.connect.config.annotation.CurrentUserId;
import com.tatame.connect.feature.hiring.model.dto.HiringRequestDto;
import com.tatame.connect.feature.hiring.model.dto.HiringResponseDto;
import com.tatame.connect.feature.hiring.service.HiringService;
import jakarta.validation.Valid;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/tatame/hirings")
public class HiringController {

    private final HiringService hiringService;

    @PostMapping
    public ResponseEntity<HiringResponseDto> create(
        @CurrentUserId UUID academiaId,
        @RequestBody @Valid HiringRequestDto request
    ) {
        return ResponseEntity.ok(hiringService.create(academiaId, request));
    }

    @GetMapping("/{id}")
    public ResponseEntity<HiringResponseDto> getById(
        @CurrentUserId UUID userId,
        @PathVariable UUID id
    ) {
        return ResponseEntity.ok(hiringService.getById(userId, id));
    }
}
