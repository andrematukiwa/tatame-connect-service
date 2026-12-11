package com.tatame.connect.feature.academia.model.dto;

import com.tatame.connect.feature.academia.model.domain.TipoEspacoEnum;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Dados da academia que um professor pode ver.
 * Sem WhatsApp e sem o nome do responsavel: o contato so e liberado depois que o
 * professor demonstrar interesse em uma vaga (proxima etapa).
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
