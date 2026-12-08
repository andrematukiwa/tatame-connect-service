package com.tatame.connect.feature.review.controller;

import com.tatame.connect.config.annotation.CurrentUserId;
import com.tatame.connect.feature.review.model.dto.ReviewRequestDto;
import com.tatame.connect.feature.review.model.dto.ReviewResponseDto;
import com.tatame.connect.feature.review.service.ReviewService;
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
@RequestMapping("/api/tatame/reviews")
public class ReviewController {

    private final ReviewService reviewService;

    @PostMapping
    public ResponseEntity<ReviewResponseDto> create(
        @CurrentUserId UUID academiaId,
        @RequestBody @Valid ReviewRequestDto request
    ) {
        return ResponseEntity.ok(reviewService.create(academiaId, request));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ReviewResponseDto> getById(
        @CurrentUserId UUID userId,
        @PathVariable UUID id
    ) {
        return ResponseEntity.ok(reviewService.getById(userId, id));
    }
}
