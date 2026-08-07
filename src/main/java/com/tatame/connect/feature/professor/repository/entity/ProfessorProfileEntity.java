package com.tatame.connect.feature.professor.repository.entity;

import com.tatame.connect.feature.professor.model.domain.DisponibilidadeEnum;
import com.tatame.connect.feature.professor.model.domain.EspecialidadeEnum;
import com.tatame.connect.feature.professor.model.domain.FaixaEnum;
import com.tatame.connect.shared.BaseEntity;
import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.JoinColumn;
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
@Table(name = "professor_profile", schema = "tatame")
@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
@EqualsAndHashCode(callSuper = false)
public class ProfessorProfileEntity extends BaseEntity {

    @Column(name = "user_id", nullable = false, unique = true)
    private UUID userId;

    @Column(name = "nome", nullable = false)
    private String nome;

    @Enumerated(EnumType.STRING)
    @Column(name = "faixa", nullable = false, length = 20)
    private FaixaEnum faixa;

    @Column(name = "equipe")
    private String equipe;

    @Column(name = "anos_experiencia", nullable = false)
    private Integer anosExperiencia;

    @ElementCollection(targetClass = EspecialidadeEnum.class, fetch = jakarta.persistence.FetchType.EAGER)
    @CollectionTable(
        name = "professor_profile_especialidade",
        schema = "tatame",
        joinColumns = @JoinColumn(name = "professor_profile_id")
    )
    @Enumerated(EnumType.STRING)
    @Column(name = "especialidade", nullable = false, length = 30)
    @Builder.Default
    private Set<EspecialidadeEnum> especialidades = new HashSet<>();

    @ElementCollection(targetClass = DisponibilidadeEnum.class, fetch = jakarta.persistence.FetchType.EAGER)
    @CollectionTable(
        name = "professor_profile_disponibilidade",
        schema = "tatame",
        joinColumns = @JoinColumn(name = "professor_profile_id")
    )
    @Enumerated(EnumType.STRING)
    @Column(name = "disponibilidade", nullable = false, length = 30)
    @Builder.Default
    private Set<DisponibilidadeEnum> disponibilidade = new HashSet<>();

    @Column(name = "valor_pretendido", precision = 12, scale = 2)
    private BigDecimal valorPretendido;

    @Column(name = "bio", columnDefinition = "text")
    private String bio;

    @Column(name = "cidade", nullable = false)
    private String cidade;

    @Column(name = "bairro")
    private String bairro;
}
