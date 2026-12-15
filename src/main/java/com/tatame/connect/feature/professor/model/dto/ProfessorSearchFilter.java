package com.tatame.connect.feature.professor.model.dto;

import com.tatame.connect.feature.professor.model.domain.DiaSemanaEnum;
import com.tatame.connect.feature.professor.model.domain.EspecialidadeEnum;
import com.tatame.connect.feature.professor.model.domain.FaixaEnum;
import com.tatame.connect.feature.professor.model.domain.PeriodoEnum;
import com.tatame.connect.feature.modalidade.model.domain.ModalidadeEnum;
import java.math.BigDecimal;

public record ProfessorSearchFilter(
    String cidade,
    /** Formato antigo: faixa de Jiu-Jítsu exata. */
    FaixaEnum faixa,
    ModalidadeEnum modalidade,
    /** Código da graduação no catálogo da modalidade; traz essa graduação ou acima. */
    String graduacaoMinima,
    EspecialidadeEnum especialidade,
    DiaSemanaEnum diaSemana,
    PeriodoEnum periodo,
    BigDecimal valorMin,
    BigDecimal valorMax
) {}
