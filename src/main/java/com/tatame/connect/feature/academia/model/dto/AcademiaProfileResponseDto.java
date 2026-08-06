package com.tatame.connect.feature.academia.model.dto;

import com.tatame.connect.feature.academia.model.domain.EstruturaEnum;
import com.tatame.connect.feature.academia.model.domain.TipoEspacoEnum;
import java.util.Set;
import java.util.UUID;

public record AcademiaProfileResponseDto(
    UUID id,
    UUID userId,
    String nome,
    String responsavel,
    TipoEspacoEnum tipoEspaco,
    Set<EstruturaEnum> estrutura,
    String enderecoAproximado,
    String cidade,
    String bairro,
    boolean verificado
) {
}
