package com.tatame.connect.feature.professor.converter;

import com.tatame.connect.feature.modalidade.model.domain.Graduacao;
import com.tatame.connect.feature.modalidade.model.domain.ModalidadeEnum;
import com.tatame.connect.feature.professor.model.dto.ProfessorModalidadeResponseDto;
import com.tatame.connect.feature.professor.repository.entity.ProfessorModalidadeEntity;
import java.util.List;
import java.util.Optional;
import com.tatame.connect.feature.professor.model.dto.ProfessorResponseDto;
import com.tatame.connect.feature.professor.model.dto.ProfessorSignupRequestDto;
import com.tatame.connect.feature.professor.model.dto.ProfessorUpdateRequestDto;
import com.tatame.connect.feature.professor.repository.entity.ProfessorProfileEntity;
import java.util.UUID;

public final class ProfessorConverter {

    private ProfessorConverter() {}

    public static ProfessorProfileEntity toEntity(UUID userId, ProfessorSignupRequestDto dto) {
        return ProfessorProfileEntity.builder()
            .userId(userId)
            .nomeCompleto(dto.getNomeCompleto())
            .telefoneWhatsapp(dto.getTelefoneWhatsapp())
            .cidade(dto.getCidade())
            .bairro(dto.getBairro())
            .valorPretendido(dto.getValorPretendido())
            .tipoCobranca(dto.getTipoCobranca())
            .bio(dto.getBio())
            .especialidades(dto.getEspecialidades())
            .diasDisponiveis(dto.getDiasDisponiveis())
            .periodosDisponiveis(dto.getPeriodosDisponiveis())
            .build();
    }

    public static void updateEntity(ProfessorProfileEntity entity, ProfessorUpdateRequestDto dto) {
        entity.setNomeCompleto(dto.getNomeCompleto());
        entity.setTelefoneWhatsapp(dto.getTelefoneWhatsapp());
        entity.setCidade(dto.getCidade());
        entity.setBairro(dto.getBairro());
        entity.setValorPretendido(dto.getValorPretendido());
        entity.setTipoCobranca(dto.getTipoCobranca());
        entity.setBio(dto.getBio());
        entity.setEspecialidades(dto.getEspecialidades());
        entity.setDiasDisponiveis(dto.getDiasDisponiveis());
        entity.setPeriodosDisponiveis(dto.getPeriodosDisponiveis());
    }

    /** Signup/update não gravam modalidades aqui: ver ModalidadesDoProfessor.aplicar. */
    public static ProfessorModalidadeResponseDto toModalidadeDto(ProfessorModalidadeEntity entity) {
        ModalidadeEnum modalidade = entity.getModalidade();
        Optional<Graduacao> graduacao = Optional.ofNullable(entity.getGraduacao()).flatMap(modalidade::graduacao);
        return ProfessorModalidadeResponseDto.builder()
            .modalidade(modalidade)
            .modalidadeNome(modalidade == ModalidadeEnum.OUTRA ? entity.getNomeOutra() : modalidade.getNome())
            .grupo(modalidade.getGrupo())
            .graduacao(entity.getGraduacao())
            // Na OUTRA a graduação é texto livre e já é o próprio nome.
            .graduacaoNome(graduacao.map(Graduacao::nome).orElse(entity.getGraduacao()))
            .graduacaoCores(graduacao.map(Graduacao::cores).orElse(List.of()))
            .tempoExperienciaAnos(entity.getTempoExperienciaAnos())
            .equipeLinhagem(entity.getEquipeLinhagem())
            .cartelVitorias(entity.getCartelVitorias())
            .cartelDerrotas(entity.getCartelDerrotas())
            .cartelEmpates(entity.getCartelEmpates())
            .titulos(entity.getTitulos())
            .build();
    }

    public static ProfessorResponseDto toResponseDto(ProfessorProfileEntity entity) {
        return ProfessorResponseDto.builder()
            .id(entity.getId())
            .nomeCompleto(entity.getNomeCompleto())
            .telefoneWhatsapp(entity.getTelefoneWhatsapp())
            .cidade(entity.getCidade())
            .bairro(entity.getBairro())
            .fotoUrl(entity.getFotoUrl())
            .certificadoUrl(entity.getCertificadoUrl())
            .modalidades(entity.getModalidades().stream().map(ProfessorConverter::toModalidadeDto).toList())
            .faixa(entity.getFaixa())
            .equipeLinhagem(entity.getEquipeLinhagem())
            .tempoExperienciaAnos(entity.getTempoExperienciaAnos())
            .valorPretendido(entity.getValorPretendido())
            .tipoCobranca(entity.getTipoCobranca())
            .bio(entity.getBio())
            .especialidades(entity.getEspecialidades())
            .diasDisponiveis(entity.getDiasDisponiveis())
            .periodosDisponiveis(entity.getPeriodosDisponiveis())
            .criadoEm(entity.getCriadoEm())
            .build();
    }
}
