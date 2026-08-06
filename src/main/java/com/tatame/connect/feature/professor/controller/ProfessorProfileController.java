package com.tatame.connect.feature.professor.controller;

import com.tatame.connect.config.annotation.CurrentUserId;
import com.tatame.connect.feature.professor.converter.ProfessorProfileConverter;
import com.tatame.connect.feature.professor.model.domain.EspecialidadeEnum;
import com.tatame.connect.feature.professor.model.domain.FaixaEnum;
import com.tatame.connect.feature.professor.model.dto.ProfessorProfileRequestDto;
import com.tatame.connect.feature.professor.model.dto.ProfessorProfileResponseDto;
import com.tatame.connect.feature.professor.service.ProfessorProfileService;
import jakarta.validation.Valid;
import java.math.BigDecimal;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/tatame/professores")
public class ProfessorProfileController {

    private final ProfessorProfileService professorProfileService;

    @PostMapping
    public ResponseEntity<ProfessorProfileResponseDto> create(
        @CurrentUserId UUID userId,
        @RequestBody @Valid ProfessorProfileRequestDto request
    ) {
        return ResponseEntity.ok(
            professorProfileService.create(userId, ProfessorProfileConverter.toDomain(request))
        );
    }

    @PutMapping("/me")
    public ResponseEntity<ProfessorProfileResponseDto> updateMine(
        @CurrentUserId UUID userId,
        @RequestBody @Valid ProfessorProfileRequestDto request
    ) {
        return ResponseEntity.ok(
            professorProfileService.update(userId, ProfessorProfileConverter.toDomain(request))
        );
    }

    @GetMapping("/me")
    public ResponseEntity<ProfessorProfileResponseDto> getMine(@CurrentUserId UUID userId) {
        return ResponseEntity.ok(professorProfileService.getByUserId(userId));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProfessorProfileResponseDto> getById(@PathVariable UUID id) {
        return ResponseEntity.ok(professorProfileService.getById(id));
    }

    @GetMapping
    public ResponseEntity<Page<ProfessorProfileResponseDto>> search(
        @RequestParam(required = false) String cidade,
        @RequestParam(required = false) FaixaEnum faixaMinima,
        @RequestParam(required = false) EspecialidadeEnum especialidade,
        @RequestParam(required = false) BigDecimal valorMin,
        @RequestParam(required = false) BigDecimal valorMax,
        Pageable pageable
    ) {
        return ResponseEntity.ok(
            professorProfileService.search(
                cidade,
                faixaMinima,
                especialidade,
                valorMin,
                valorMax,
                pageable
            )
        );
    }
}
