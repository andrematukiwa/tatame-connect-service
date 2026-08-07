package com.tatame.connect.feature.vaga.repository.entity;

import com.tatame.connect.feature.professor.model.domain.EspecialidadeEnum;
import com.tatame.connect.feature.professor.model.domain.FaixaEnum;
import com.tatame.connect.feature.vaga.model.domain.StatusVagaEnum;
import com.tatame.connect.shared.BaseEntity;
import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@Entity
@Table(name = "vaga", schema = "tatame")
@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
@EqualsAndHashCode(callSuper = false)
public class VagaEntity extends BaseEntity {

    @Column(name = "academia_id", nullable = false)
    private UUID academiaId;

    @Enumerated(EnumType.STRING)
    @Column(name = "faixa_minima", nullable = false, length = 20)
    private FaixaEnum faixaMinima;

    @ElementCollection(targetClass = EspecialidadeEnum.class, fetch = FetchType.EAGER)
    @CollectionTable(
        name = "vaga_especialidade",
        schema = "tatame",
        joinColumns = @JoinColumn(name = "vaga_id")
    )
    @Enumerated(EnumType.STRING)
    @Column(name = "especialidade", nullable = false, length = 30)
    @Builder.Default
    private Set<EspecialidadeEnum> especialidades = new HashSet<>();

    @Column(name = "experiencia_minima", nullable = false)
    private Integer experienciaMinima;

    @Column(name = "valor_oferecido", precision = 12, scale = 2)
    private BigDecimal valorOferecido;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 20)
    private StatusVagaEnum status;

    @Column(name = "horarios")
    private String horarios;

    @Column(name = "descricao", columnDefinition = "text")
    private String descricao;

    @PrePersist
    private void onCreateDefaults() {
        if (this.status == null) {
            this.status = StatusVagaEnum.ABERTA;
        }
    }
}
