package com.tatame.connect.feature.professor.model.domain;

import java.math.BigDecimal;
import java.util.Set;
import java.util.UUID;
import lombok.Builder;
import lombok.Data;

/**
 * Modelo interno de negócio do perfil de professor, desacoplado da
 * entidade JPA e do DTO de entrada da API.
 */
@Data
@Builder
public class ProfessorProfile {

    private UUID id;
    private UUID userId;
    private String nome;
    private FaixaEnum faixa;
    private String equipe;
    private Integer anosExperiencia;
    private Set<EspecialidadeEnum> especialidades;
    private Set<DisponibilidadeEnum> disponibilidade;
    private BigDecimal valorPretendido;
    private String bio;
    private String cidade;
    private String bairro;
}
