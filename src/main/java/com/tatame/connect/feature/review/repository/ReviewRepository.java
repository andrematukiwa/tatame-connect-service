package com.tatame.connect.feature.review.repository;

import com.tatame.connect.feature.review.repository.entity.ReviewEntity;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReviewRepository extends JpaRepository<ReviewEntity, UUID> {

    boolean existsByHiringId(UUID hiringId);
}
