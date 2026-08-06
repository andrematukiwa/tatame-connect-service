package com.tatame.connect.feature.vaga.repository;

import com.tatame.connect.feature.vaga.repository.entity.VagaHistoryEntity;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VagaHistoryRepository extends JpaRepository<VagaHistoryEntity, UUID> {
}
