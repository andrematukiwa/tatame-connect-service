package com.tatame.connect.feature.review.service;

import com.tatame.connect.feature.review.model.dto.ReviewRequestDto;
import com.tatame.connect.feature.review.model.dto.ReviewResponseDto;
import java.util.UUID;

public interface ReviewService {

    ReviewResponseDto create(UUID academiaId, ReviewRequestDto request);

    ReviewResponseDto getById(UUID currentUserId, UUID id);
}
