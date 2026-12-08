package com.tatame.connect.feature.hiring.service;

import com.tatame.connect.feature.hiring.model.dto.HiringRequestDto;
import com.tatame.connect.feature.hiring.model.dto.HiringResponseDto;
import java.util.UUID;

public interface HiringService {

    HiringResponseDto create(UUID academiaId, HiringRequestDto request);

    HiringResponseDto getById(UUID currentUserId, UUID id);
}
