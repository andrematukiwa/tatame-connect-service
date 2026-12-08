package com.tatame.connect.feature.hiring.repository;

import com.tatame.connect.feature.hiring.repository.entity.HiringEntity;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HiringRepository extends JpaRepository<HiringEntity, UUID> {

    boolean existsByVagaId(UUID vagaId);
}
