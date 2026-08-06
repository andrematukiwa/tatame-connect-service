package com.tatame.connect.feature.vaga.repository;

import com.tatame.connect.feature.vaga.repository.entity.VagaEntity;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface VagaRepository
    extends JpaRepository<VagaEntity, UUID>, JpaSpecificationExecutor<VagaEntity> {
}
