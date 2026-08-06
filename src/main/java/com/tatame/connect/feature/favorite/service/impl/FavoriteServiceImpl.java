package com.tatame.connect.feature.favorite.service.impl;

import com.tatame.connect.feature.favorite.converter.FavoriteConverter;
import com.tatame.connect.feature.favorite.exception.FavoriteAlreadyExistsException;
import com.tatame.connect.feature.favorite.exception.FavoriteNotFoundException;
import com.tatame.connect.feature.favorite.model.dto.FavoriteResponseDto;
import com.tatame.connect.feature.favorite.repository.FavoriteRepository;
import com.tatame.connect.feature.favorite.repository.entity.FavoriteEntity;
import com.tatame.connect.feature.favorite.service.FavoriteService;
import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class FavoriteServiceImpl implements FavoriteService {

    private final FavoriteRepository favoriteRepository;

    @Override
    @Transactional
    public FavoriteResponseDto add(UUID userId, UUID alvoId) {
        if (favoriteRepository.existsByUserIdAndAlvoId(userId, alvoId)) {
            throw new FavoriteAlreadyExistsException();
        }

        FavoriteEntity entity = FavoriteEntity
            .builder()
            .userId(userId)
            .alvoId(alvoId)
            .build();

        favoriteRepository.save(entity);

        return FavoriteConverter.toResponseDto(entity);
    }

    @Override
    @Transactional
    public void remove(UUID userId, UUID alvoId) {
        FavoriteEntity entity = favoriteRepository
            .findByUserIdAndAlvoId(userId, alvoId)
            .orElseThrow(FavoriteNotFoundException::new);

        favoriteRepository.delete(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public List<FavoriteResponseDto> getMine(UUID userId) {
        return favoriteRepository
            .findByUserId(userId)
            .stream()
            .map(FavoriteConverter::toResponseDto)
            .toList();
    }
}
