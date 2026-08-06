package com.tatame.connect.feature.vaga.controller;

import com.tatame.connect.config.annotation.CurrentUserId;
import com.tatame.connect.feature.professor.model.domain.EspecialidadeEnum;
import com.tatame.connect.feature.professor.model.domain.FaixaEnum;
import com.tatame.connect.feature.vaga.converter.VagaConverter;
import com.tatame.connect.feature.vaga.model.domain.StatusVagaEnum;
import com.tatame.connect.feature.vaga.model.dto.VagaRequestDto;
import com.tatame.connect.feature.vaga.model.dto.VagaResponseDto;
import com.tatame.connect.feature.vaga.model.dto.VagaStatusUpdateDto;
import com.tatame.connect.feature.vaga.service.VagaService;
import jakarta.validation.Valid;
import java.math.BigDecimal;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/tatame/vagas")
public class VagaController {

    private final VagaService vagaService;

    @PostMapping
    public ResponseEntity<VagaResponseDto> create(
        @CurrentUserId UUID academiaId,
        @RequestBody @Valid VagaRequestDto request
    ) {
        return ResponseEntity.ok(
            vagaService.create(academiaId, VagaConverter.toDomain(request))
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<VagaResponseDto> update(
        @CurrentUserId UUID academiaId,
        @PathVariable UUID id,
        @RequestBody @Valid VagaRequestDto request
    ) {
        return ResponseEntity.ok(
            vagaService.update(academiaId, id, VagaConverter.toDomain(request))
        );
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<VagaResponseDto> updateStatus(
        @CurrentUserId UUID academiaId,
        @PathVariable UUID id,
        @RequestBody @Valid VagaStatusUpdateDto request
    ) {
        return ResponseEntity.ok(
            vagaService.updateStatus(academiaId, id, request.status())
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<VagaResponseDto> getById(@PathVariable UUID id) {
        return ResponseEntity.ok(vagaService.getById(id));
    }

    @GetMapping
    public ResponseEntity<Page<VagaResponseDto>> search(
        @RequestParam(required = false) String cidade,
        @RequestParam(required = false) FaixaEnum faixaMinima,
        @RequestParam(required = false) EspecialidadeEnum especialidade,
        @RequestParam(required = false) BigDecimal valorMin,
        @RequestParam(required = false) BigDecimal valorMax,
        @RequestParam(required = false) StatusVagaEnum status,
        Pageable pageable
    ) {
        return ResponseEntity.ok(
            vagaService.search(
                cidade,
                faixaMinima,
                especialidade,
                valorMin,
                valorMax,
                status,
                pageable
            )
        );
    }
}
