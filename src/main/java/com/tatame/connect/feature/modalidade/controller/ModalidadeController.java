package com.tatame.connect.feature.modalidade.controller;

import com.tatame.connect.feature.modalidade.model.domain.ModalidadeEnum;
import com.tatame.connect.feature.modalidade.model.dto.ModalidadeResponseDto;
import java.time.Duration;
import java.util.Arrays;
import java.util.List;
import org.springframework.http.CacheControl;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/** Catálogo público: o cadastro do professor precisa dele antes do login. */
@RestController
@RequestMapping("/modalidades")
public class ModalidadeController {

    private static final List<ModalidadeResponseDto> CATALOGO =
        Arrays.stream(ModalidadeEnum.values()).map(ModalidadeResponseDto::of).toList();

    @GetMapping
    public ResponseEntity<List<ModalidadeResponseDto>> listar() {
        return ResponseEntity.ok()
            .cacheControl(CacheControl.maxAge(Duration.ofHours(1)).cachePublic())
            .body(CATALOGO);
    }
}
