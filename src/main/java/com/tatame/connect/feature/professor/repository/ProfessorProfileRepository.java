package com.tatame.connect.feature.professor.repository;

import com.tatame.connect.feature.professor.model.domain.EspecialidadeEnum;
import com.tatame.connect.feature.professor.model.domain.FaixaEnum;
import com.tatame.connect.feature.professor.repository.entity.ProfessorProfileEntity;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ProfessorProfileRepository
    extends JpaRepository<ProfessorProfileEntity, UUID>,
        JpaSpecificationExecutor<ProfessorProfileEntity> {

    Optional<ProfessorProfileEntity> findByUserId(UUID userId);

    boolean existsByUserId(UUID userId);

    @Query(
        "select distinct p from ProfessorProfileEntity p join p.especialidades esp "
            + "where lower(p.cidade) = lower(:cidade) "
            + "and p.faixa in :faixasElegiveis "
            + "and esp in :especialidades"
    )
    List<ProfessorProfileEntity> findCompativeis(
        @Param("cidade") String cidade,
        @Param("faixasElegiveis") List<FaixaEnum> faixasElegiveis,
        @Param("especialidades") List<EspecialidadeEnum> especialidades
    );
}
