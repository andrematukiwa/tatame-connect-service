package com.tatame.connect.feature.vaga.model.domain;

import com.tatame.connect.feature.professor.model.domain.EspecialidadeEnum;
import com.tatame.connect.feature.professor.model.domain.FaixaEnum;
import java.math.BigDecimal;
import java.util.Set;
import java.util.UUID;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class Vaga {

    private UUID id;
    private UUID academiaId;
    private FaixaEnum faixaMinima;
    private Set<EspecialidadeEnum> especialidades;
    private Integer experienciaMinima;
    private BigDecimal valorOferecido;
    private StatusVagaEnum status;
    private String horarios;
    private String descricao;
}
