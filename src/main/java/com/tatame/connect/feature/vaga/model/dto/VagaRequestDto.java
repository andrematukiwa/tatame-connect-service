package com.tatame.connect.feature.vaga.model.dto;

import com.tatame.connect.feature.professor.model.domain.EspecialidadeEnum;
import com.tatame.connect.feature.professor.model.domain.FaixaEnum;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.util.Set;
import lombok.Data;

@Data
public class VagaRequestDto {

    @NotNull
    private FaixaEnum faixaMinima;

    @NotEmpty
    private Set<EspecialidadeEnum> especialidades;

    @NotNull
    @Min(0)
    private Integer experienciaMinima;

    @NotNull
    @DecimalMin(value = "0.0", inclusive = true)
    private BigDecimal valorOferecido;

    private String horarios;

    private String descricao;
}
