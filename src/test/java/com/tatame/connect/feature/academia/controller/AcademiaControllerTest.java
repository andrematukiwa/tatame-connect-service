package com.tatame.connect.feature.academia.controller;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.argThat;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.tatame.connect.feature.academia.model.domain.TipoEspacoEnum;
import com.tatame.connect.feature.academia.model.dto.AcademiaDetailResponseDto;
import com.tatame.connect.feature.academia.model.dto.AcademiaPublicResponseDto;
import com.tatame.connect.feature.academia.service.AcademiaService;
import java.util.List;
import java.util.UUID;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(controllers = AcademiaController.class)
@AutoConfigureMockMvc(addFilters = false)
class AcademiaControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private AcademiaService academiaService;

    private AcademiaPublicResponseDto academia() {
        return AcademiaPublicResponseDto.builder()
            .id(UUID.randomUUID())
            .nomeAcademia("Gracie Barra Mooca")
            .cidade("Sao Paulo")
            .bairro("Mooca")
            .tipoEspaco(TipoEspacoEnum.ACADEMIA)
            .build();
    }

    @Test
    void search_repassaFiltrosEOrdenaPorNome_semExporContato() throws Exception {
        when(academiaService.search(any(), any()))
            .thenReturn(new PageImpl<>(List.of(academia()), PageRequest.of(0, 20), 1));

        mockMvc.perform(get("/academias").param("cidade", "Sao Paulo").param("tipoEspaco", "ACADEMIA"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.content[0].nomeAcademia").value("Gracie Barra Mooca"))
            .andExpect(jsonPath("$.content[0].telefoneWhatsapp").doesNotExist())
            .andExpect(jsonPath("$.content[0].responsavel").doesNotExist());

        verify(academiaService).search(
            argThat(f -> "Sao Paulo".equals(f.cidade()) && f.tipoEspaco() == TipoEspacoEnum.ACADEMIA),
            argThat(p -> p.getSort().getOrderFor("nomeAcademia") != null)
        );
    }

    @Test
    void getById_devolveWhatsappMasNaoResponsavel() throws Exception {
        AcademiaDetailResponseDto dto = AcademiaDetailResponseDto.builder()
            .id(UUID.randomUUID())
            .nomeAcademia("Gracie Barra Mooca")
            .telefoneWhatsapp("(11) 99999-0000")
            .bairro("Mooca")
            .build();
        when(academiaService.getById(dto.getId())).thenReturn(dto);

        mockMvc.perform(get("/academias/{id}", dto.getId()))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.bairro").value("Mooca"))
            .andExpect(jsonPath("$.telefoneWhatsapp").value("(11) 99999-0000"))
            .andExpect(jsonPath("$.responsavel").doesNotExist());
    }

    @Test
    void search_tipoEspacoInvalido_retorna400() throws Exception {
        mockMvc.perform(get("/academias").param("tipoEspaco", "NAO_EXISTE"))
            .andExpect(status().isBadRequest());
    }
}
