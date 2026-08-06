package com.tatame.connect.feature.professor.repository;

import com.tatame.connect.feature.professor.repository.entity.ProfessorProfileHistoryEntity;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProfessorProfileHistoryRepository
    extends JpaRepository<ProfessorProfileHistoryEntity, UUID> {
}
