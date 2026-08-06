package com.tatame.connect.feature.academia.controller;

import com.tatame.connect.config.annotation.CurrentUserId;
import com.tatame.connect.feature.academia.converter.AcademiaProfileConverter;
import com.tatame.connect.feature.academia.model.dto.AcademiaProfileRequestDto;
import com.tatame.connect.feature.academia.model.dto.AcademiaProfileResponseDto;
import com.tatame.connect.feature.academia.service.AcademiaProfileService;
import jakarta.validation.Valid;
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
@RequestMapping("/api/tatame/academias")
public class AcademiaProfileController {

    private final AcademiaProfileService academiaProfileService;

    @PostMapping
    public ResponseEntity<AcademiaProfileResponseDto> create(
        @CurrentUserId UUID userId,
        @RequestBody @Valid AcademiaProfileRequestDto request
    ) {
        return ResponseEntity.ok(
            academiaProfileService.create(userId, AcademiaProfileConverter.toDomain(request))
        );
    }

    @PutMapping("/me")
    public ResponseEntity<AcademiaProfileResponseDto> updateMine(
        @CurrentUserId UUID userId,
        @RequestBody @Valid AcademiaProfileRequestDto request
    ) {
        return ResponseEntity.ok(
            academiaProfileService.update(userId, AcademiaProfileConverter.toDomain(request))
        );
    }

    @GetMapping("/me")
    public ResponseEntity<AcademiaProfileResponseDto> getMine(@CurrentUserId UUID userId) {
        return ResponseEntity.ok(academiaProfileService.getByUserId(userId));
    }

    @GetMapping("/{id}")
    public ResponseEntity<AcademiaProfileResponseDto> getById(@PathVariable UUID id) {
        return ResponseEntity.ok(academiaProfileService.getById(id));
    }

    @GetMapping
    public ResponseEntity<Page<AcademiaProfileResponseDto>> search(
        @RequestParam(required = false) String cidade,
        Pageable pageable
    ) {
        return ResponseEntity.ok(academiaProfileService.search(cidade, pageable));
    }
}
