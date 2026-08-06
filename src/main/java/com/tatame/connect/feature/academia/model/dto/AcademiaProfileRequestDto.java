package com.tatame.connect.feature.academia.model.dto;

import com.tatame.connect.feature.academia.model.domain.EstruturaEnum;
import com.tatame.connect.feature.academia.model.domain.TipoEspacoEnum;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.util.Set;
import lombok.Data;

@Data
public class AcademiaProfileRequestDto {

    @NotBlank
    private String nome;

    private String responsavel;

    @NotNull
    private TipoEspacoEnum tipoEspaco;

    private Set<EstruturaEnum> estrutura;

    private String enderecoAproximado;

    @NotBlank
    private String cidade;

    private String bairro;
}
