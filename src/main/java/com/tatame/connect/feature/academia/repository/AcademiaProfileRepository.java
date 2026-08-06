package com.tatame.connect.feature.academia.repository;

import com.tatame.connect.feature.academia.repository.entity.AcademiaProfileEntity;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AcademiaProfileRepository extends JpaRepository<AcademiaProfileEntity, UUID> {

    Optional<AcademiaProfileEntity> findByUserId(UUID userId);

    boolean existsByUserId(UUID userId);

    Page<AcademiaProfileEntity> findByCidadeIgnoreCase(String cidade, Pageable pageable);

    List<AcademiaProfileEntity> findByCidadeIgnoreCase(String cidade);
}
