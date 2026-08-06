package com.tatame.connect.feature.favorite.controller;

import com.tatame.connect.config.annotation.CurrentUserId;
import com.tatame.connect.feature.favorite.model.dto.FavoriteRequestDto;
import com.tatame.connect.feature.favorite.model.dto.FavoriteResponseDto;
import com.tatame.connect.feature.favorite.service.FavoriteService;
import jakarta.validation.Valid;
import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/tatame/favorites")
public class FavoriteController {

    private final FavoriteService favoriteService;

    @PostMapping
    public ResponseEntity<FavoriteResponseDto> add(
        @CurrentUserId UUID userId,
        @RequestBody @Valid FavoriteRequestDto request
    ) {
        return ResponseEntity.ok(favoriteService.add(userId, request.alvoId()));
    }

    @DeleteMapping("/{alvoId}")
    public ResponseEntity<Void> remove(
        @CurrentUserId UUID userId,
        @PathVariable UUID alvoId
    ) {
        favoriteService.remove(userId, alvoId);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public ResponseEntity<List<FavoriteResponseDto>> getMine(@CurrentUserId UUID userId) {
        return ResponseEntity.ok(favoriteService.getMine(userId));
    }
}
