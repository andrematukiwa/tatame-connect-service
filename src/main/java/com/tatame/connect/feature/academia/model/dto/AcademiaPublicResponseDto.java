package com.tatame.connect.feature.academia.model.dto;

import com.tatame.connect.feature.academia.model.domain.TipoEspacoEnum;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Dados da academia na busca feita por professores.
 * Sem WhatsApp (que so aparece no detalhe, AcademiaDetailResponseDto) e sem o nome do responsavel.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AcademiaPublicResponseDto {

    private UUID id;
    private String nomeAcademia;
    private String cidade;
    private String bairro;
    private TipoEspacoEnum tipoEspaco;
    private String fotoCapaUrl;
}
