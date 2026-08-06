package com.tatame.connect.feature.academia.service;

import com.tatame.connect.feature.academia.model.domain.AcademiaProfile;
import com.tatame.connect.feature.academia.model.dto.AcademiaProfileResponseDto;
import java.util.UUID;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface AcademiaProfileService {

    AcademiaProfileResponseDto create(UUID userId, AcademiaProfile domain);

    AcademiaProfileResponseDto update(UUID userId, AcademiaProfile domain);

    AcademiaProfileResponseDto getById(UUID id);

    AcademiaProfileResponseDto getByUserId(UUID userId);

    Page<AcademiaProfileResponseDto> search(String cidade, Pageable pageable);
}
