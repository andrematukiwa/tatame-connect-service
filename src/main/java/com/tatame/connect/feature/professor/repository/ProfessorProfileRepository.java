package com.tatame.connect.feature.professor.repository;

import com.tatame.connect.feature.professor.repository.entity.ProfessorProfileEntity;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface ProfessorProfileRepository
    extends JpaRepository<ProfessorProfileEntity, UUID>, JpaSpecificationExecutor<ProfessorProfileEntity> {

    Optional<ProfessorProfileEntity> findByUserId(UUID userId);

    boolean existsByUserId(UUID userId);

    /** Perfil pelo id, apenas se a conta do professor estiver ativa. */
    @Query("select p from ProfessorProfileEntity p where p.id = :id "
        + "and p.userId in (select u.id from UserEntity u where u.ativo = true)")
    Optional<ProfessorProfileEntity> findActiveById(@Param("id") UUID id);
}
