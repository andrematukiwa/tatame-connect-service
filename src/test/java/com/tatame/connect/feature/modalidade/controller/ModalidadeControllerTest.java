package com.tatame.connect.feature.modalidade.controller;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.tatame.connect.feature.modalidade.model.domain.ModalidadeEnum;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(controllers = ModalidadeController.class)
@AutoConfigureMockMvc(addFilters = false)
class ModalidadeControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void listaOCatalogoEmOrdem() throws Exception {
        mockMvc.perform(get("/modalidades"))
            .andExpect(status().isOk())
            .andExpect(header().string("Cache-Control", "max-age=3600, public"))
            .andExpect(jsonPath("$.length()").value(ModalidadeEnum.values().length))
            .andExpect(jsonPath("$[0].codigo").value("JIU_JITSU"))
            .andExpect(jsonPath("$[0].nome").value("Jiu-Jítsu"))
            .andExpect(jsonPath("$[0].grupo").value("FAIXA"))
            .andExpect(jsonPath("$[0].destaque").value(true))
            .andExpect(jsonPath("$[0].grappling").value(true))
            .andExpect(jsonPath("$[0].graduacoes[1].codigo").value("AZUL"))
            .andExpect(jsonPath("$[0].graduacoes[1].nome").value("Azul"))
            .andExpect(jsonPath("$[0].graduacoes[1].cores[0]").value("#1f5fbf"));
    }
}
