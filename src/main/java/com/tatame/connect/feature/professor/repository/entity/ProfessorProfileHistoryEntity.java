package com.tatame.connect.feature.professor.repository.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Snapshot histórico do {@code valorPretendido} do professor. É criado
 * pelo service ANTES de persistir uma alteração desse campo, permitindo
 * reconstruir a linha do tempo de valores pedidos.
 */
@Entity
@Table(name = "professor_profile_history", schema = "tatame")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProfessorProfileHistoryEntity {

    @Id
    @Column(name = "history_id")
    private UUID historyId;

    @Column(name = "professor_profile_id", nullable = false)
    private UUID professorProfileId;

    @Column(name = "valor_pretendido", precision = 12, scale = 2)
    private BigDecimal valorPretendido;

    @Column(name = "history_date", nullable = false)
    private LocalDateTime historyDate;

    public static ProfessorProfileHistoryEntity from(ProfessorProfileEntity entity) {
        return ProfessorProfileHistoryEntity
            .builder()
            .professorProfileId(entity.getId())
            .valorPretendido(entity.getValorPretendido())
            .build();
    }

    @PrePersist
    protected void onCreate() {
        if (this.historyId == null) {
            this.historyId = UUID.randomUUID();
        }
        if (this.historyDate == null) {
            this.historyDate = LocalDateTime.now();
        }
    }
}
