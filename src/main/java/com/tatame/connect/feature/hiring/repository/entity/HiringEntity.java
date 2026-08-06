package com.tatame.connect.feature.hiring.repository.entity;

import com.tatame.connect.shared.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import java.time.LocalDateTime;
import java.util.UUID;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

/**
 * Criada quando a academia fecha uma vaga escolhendo um professor.
 * `confirmadoEm` é o instante de negócio da contratação (pode ser
 * usado futuramente para agendar a confirmação), distinto do
 * `createdAt` de auditoria herdado de {@link BaseEntity}.
 */
@Entity
@Table(name = "hiring", schema = "tatame")
@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
@EqualsAndHashCode(callSuper = false)
public class HiringEntity extends BaseEntity {

    @Column(name = "vaga_id", nullable = false)
    private UUID vagaId;

    @Column(name = "professor_id", nullable = false)
    private UUID professorId;

    @Column(name = "confirmado_em", nullable = false)
    private LocalDateTime confirmadoEm;

    @PrePersist
    private void onCreateDefaults() {
        if (this.confirmadoEm == null) {
            this.confirmadoEm = LocalDateTime.now();
        }
    }
}
