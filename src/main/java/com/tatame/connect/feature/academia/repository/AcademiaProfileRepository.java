package com.tatame.connect.feature.academia.repository;

import com.tatame.connect.feature.academia.repository.entity.AcademiaProfileEntity;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface AcademiaProfileRepository
    extends JpaRepository<AcademiaProfileEntity, UUID>, JpaSpecificationExecutor<AcademiaProfileEntity> {

    Optional<AcademiaProfileEntity> findByUserId(UUID userId);

    boolean existsByUserId(UUID userId);

    /** Perfil pelo id, apenas se a conta da academia estiver ativa. */
    @Query("select a from AcademiaProfileEntity a where a.id = :id "
        + "and a.userId in (select u.id from UserEntity u where u.ativo = true)")
    Optional<AcademiaProfileEntity> findActiveById(@Param("id") UUID id);
}
