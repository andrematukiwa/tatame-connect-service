package com.tatame.connect.feature.vaga.repository.entity;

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
 * Snapshot histórico do {@code valorOferecido} da vaga, criado pelo
 * service antes de persistir uma alteração desse campo.
 */
@Entity
@Table(name = "vaga_history", schema = "tatame")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class VagaHistoryEntity {

    @Id
    @Column(name = "history_id")
    private UUID historyId;

    @Column(name = "vaga_id", nullable = false)
    private UUID vagaId;

    @Column(name = "valor_oferecido", precision = 12, scale = 2)
    private BigDecimal valorOferecido;

    @Column(name = "history_date", nullable = false)
    private LocalDateTime historyDate;

    public static VagaHistoryEntity from(VagaEntity entity) {
        return VagaHistoryEntity
            .builder()
            .vagaId(entity.getId())
            .valorOferecido(entity.getValorOferecido())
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
