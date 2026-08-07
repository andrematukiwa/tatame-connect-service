package com.tatame.connect.feature.professor.model.dto;

import com.tatame.connect.feature.professor.model.domain.DisponibilidadeEnum;
import com.tatame.connect.feature.professor.model.domain.EspecialidadeEnum;
import com.tatame.connect.feature.professor.model.domain.FaixaEnum;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.util.Set;
import lombok.Data;

@Data
public class ProfessorProfileRequestDto {

    @NotBlank
    private String nome;

    @NotNull
    private FaixaEnum faixa;

    private String equipe;

    @NotNull
    @Min(0)
    private Integer anosExperiencia;

    @NotEmpty
    private Set<EspecialidadeEnum> especialidades;

    private Set<DisponibilidadeEnum> disponibilidade;

    @NotNull
    @DecimalMin(value = "0.0", inclusive = true)
    private BigDecimal valorPretendido;

    private String bio;

    @NotBlank
    private String cidade;

    private String bairro;
}
