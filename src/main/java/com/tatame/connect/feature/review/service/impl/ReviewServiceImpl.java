package com.tatame.connect.feature.review.service.impl;

import com.tatame.connect.feature.hiring.repository.HiringRepository;
import com.tatame.connect.feature.hiring.repository.entity.HiringEntity;
import com.tatame.connect.feature.review.converter.ReviewConverter;
import com.tatame.connect.feature.review.exception.HiringNotFoundForReviewException;
import com.tatame.connect.feature.review.exception.ReviewAlreadyExistsException;
import com.tatame.connect.feature.review.model.dto.ReviewRequestDto;
import com.tatame.connect.feature.review.model.dto.ReviewResponseDto;
import com.tatame.connect.feature.review.repository.ReviewRepository;
import com.tatame.connect.feature.review.repository.entity.ReviewEntity;
import com.tatame.connect.feature.review.service.ReviewService;
import com.tatame.connect.exception.base.NotFoundException;
import com.tatame.connect.feature.vaga.repository.VagaRepository;
import com.tatame.connect.feature.vaga.repository.entity.VagaEntity;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class ReviewServiceImpl implements ReviewService {

    private final ReviewRepository reviewRepository;
    private final HiringRepository hiringRepository;
    private final VagaRepository vagaRepository;

    @Override
    @Transactional
    public ReviewResponseDto create(UUID academiaId, ReviewRequestDto request) {
        HiringEntity hiring = hiringRepository
            .findById(request.getHiringId())
            .orElseThrow(HiringNotFoundForReviewException::new);

        VagaEntity vaga = vagaRepository
            .findById(hiring.getVagaId())
            .orElseThrow(HiringNotFoundForReviewException::new);

        if (!vaga.getAcademiaId().equals(academiaId)) {
            // Não revelamos que o Hiring existe para outra academia.
            throw new HiringNotFoundForReviewException();
        }

        if (reviewRepository.existsByHiringId(hiring.getId())) {
            throw new ReviewAlreadyExistsException();
        }

        ReviewEntity review = ReviewConverter.toEntity(request);
        reviewRepository.save(review);

        return ReviewConverter.toResponseDto(review);
    }

    @Override
    @Transactional(readOnly = true)
    public ReviewResponseDto getById(UUID currentUserId, UUID id) {
        ReviewEntity review = reviewRepository
            .findById(id)
            .orElseThrow(() -> new NotFoundException("Avaliação não encontrada: " + id));

        boolean envolvido = hiringRepository
            .findById(review.getHiringId())
            .map(hiring -> hiring.getProfessorId().equals(currentUserId)
                || vagaRepository
                    .findById(hiring.getVagaId())
                    .map(vaga -> vaga.getAcademiaId().equals(currentUserId))
                    .orElse(false))
            .orElse(false);

        if (!envolvido) {
            throw new NotFoundException("Avaliação não encontrada: " + id);
        }

        return ReviewConverter.toResponseDto(review);
    }
}
