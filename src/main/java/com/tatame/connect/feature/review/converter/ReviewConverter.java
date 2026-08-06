package com.tatame.connect.feature.review.converter;

import com.tatame.connect.feature.review.model.dto.ReviewRequestDto;
import com.tatame.connect.feature.review.model.dto.ReviewResponseDto;
import com.tatame.connect.feature.review.repository.entity.ReviewEntity;

public final class ReviewConverter {

    private ReviewConverter() {
    }

    public static ReviewEntity toEntity(ReviewRequestDto dto) {
        return ReviewEntity
            .builder()
            .hiringId(dto.getHiringId())
            .nota(dto.getNota())
            .comentario(dto.getComentario())
            .build();
    }

    public static ReviewResponseDto toResponseDto(ReviewEntity entity) {
        return new ReviewResponseDto(
            entity.getId(),
            entity.getHiringId(),
            entity.getNota(),
            entity.getComentario(),
            entity.getCreatedAt()
        );
    }
}
