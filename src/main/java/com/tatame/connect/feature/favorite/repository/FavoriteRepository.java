package com.tatame.connect.feature.favorite.repository;

import com.tatame.connect.feature.favorite.repository.entity.FavoriteEntity;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FavoriteRepository extends JpaRepository<FavoriteEntity, UUID> {

    List<FavoriteEntity> findByUserId(UUID userId);

    Optional<FavoriteEntity> findByUserIdAndAlvoId(UUID userId, UUID alvoId);

    boolean existsByUserIdAndAlvoId(UUID userId, UUID alvoId);
}
