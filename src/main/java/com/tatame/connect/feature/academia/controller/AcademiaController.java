package com.tatame.connect.feature.academia.controller;

import com.tatame.connect.feature.academia.model.domain.TipoEspacoEnum;
import com.tatame.connect.feature.academia.model.dto.AcademiaDetailResponseDto;
import com.tatame.connect.feature.academia.model.dto.AcademiaPublicResponseDto;
import com.tatame.connect.feature.academia.model.dto.AcademiaResponseDto;
import com.tatame.connect.feature.academia.model.dto.AcademiaSearchFilter;
import com.tatame.connect.feature.academia.model.dto.AcademiaSignupRequestDto;
import com.tatame.connect.feature.academia.model.dto.AcademiaUpdateRequestDto;
import com.tatame.connect.feature.academia.service.AcademiaService;
import com.tatame.connect.feature.auth.model.dto.AuthResponseDto;
import jakarta.validation.Valid;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequiredArgsConstructor
@RequestMapping("/academias")
public class AcademiaController {

    private final AcademiaService academiaService;

    @PostMapping("/signup")
    public ResponseEntity<AuthResponseDto> signup(@RequestBody @Valid AcademiaSignupRequestDto request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(academiaService.signup(request));
    }

    @PreAuthorize("hasRole('ACADEMIA')")
    @GetMapping("/me")
    public ResponseEntity<AcademiaResponseDto> getMyProfile(@AuthenticationPrincipal UUID userId) {
        return ResponseEntity.ok(academiaService.getMyProfile(userId));
    }

    @PreAuthorize("hasRole('ACADEMIA')")
    @PutMapping("/me")
    public ResponseEntity<AcademiaResponseDto> updateMyProfile(
        @AuthenticationPrincipal UUID userId,
        @RequestBody @Valid AcademiaUpdateRequestDto request
    ) {
        return ResponseEntity.ok(academiaService.updateMyProfile(userId, request));
    }

    @PreAuthorize("hasRole('ACADEMIA')")
    @PostMapping(value = "/me/foto", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<AcademiaResponseDto> updateMyPhoto(
        @AuthenticationPrincipal UUID userId,
        @RequestPart("foto") MultipartFile foto
    ) {
        return ResponseEntity.ok(academiaService.updateMyPhoto(userId, foto));
    }

    /** Busca de academias para professores. Nao inclui WhatsApp nem responsavel. */
    @PreAuthorize("hasRole('PROFESSOR')")
    @GetMapping
    public ResponseEntity<Page<AcademiaPublicResponseDto>> search(
        @RequestParam(required = false) String nome,
        @RequestParam(required = false) String cidade,
        @RequestParam(required = false) TipoEspacoEnum tipoEspaco,
        @PageableDefault(size = 20, sort = "nomeAcademia", direction = Sort.Direction.ASC) Pageable pageable
    ) {
        return ResponseEntity.ok(academiaService.search(new AcademiaSearchFilter(nome, cidade, tipoEspaco), pageable));
    }

    /** Detalhe para professores, com o WhatsApp para contato direto. Nao inclui responsavel. */
    @PreAuthorize("hasRole('PROFESSOR')")
    @GetMapping("/{id}")
    public ResponseEntity<AcademiaDetailResponseDto> getById(@PathVariable UUID id) {
        return ResponseEntity.ok(academiaService.getById(id));
    }
}
