package com.tatame.connect.feature.review.repository.entity;

import com.tatame.connect.shared.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.util.UUID;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

/**
 * Uma avaliação sempre referencia um {@code Hiring} (nunca o par
 * User/User diretamente). O campo `criadoEm` do escopo é atendido pelo
 * `createdAt` herdado de {@link BaseEntity}.
 */
@Entity
@Table(name = "review", schema = "tatame")
@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
@EqualsAndHashCode(callSuper = false)
public class ReviewEntity extends BaseEntity {

    @Column(name = "hiring_id", nullable = false, unique = true)
    private UUID hiringId;

    @Column(name = "nota", nullable = false)
    private Integer nota;

    @Column(name = "comentario", columnDefinition = "text")
    private String comentario;
}
