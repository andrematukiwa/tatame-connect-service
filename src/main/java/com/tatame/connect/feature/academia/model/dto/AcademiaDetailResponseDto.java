package com.tatame.connect.feature.academia.model.dto;

import com.tatame.connect.feature.academia.model.domain.TipoEspacoEnum;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Detalhe da academia para um professor, com o WhatsApp para contato direto.
 * O WhatsApp fica so aqui, fora da busca, para a listagem nao entregar os telefones em lote.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AcademiaDetailResponseDto {

    private UUID id;
    private String nomeAcademia;
    private String telefoneWhatsapp;
    private String cidade;
    private String bairro;
    private TipoEspacoEnum tipoEspaco;
    private String fotoCapaUrl;
}
