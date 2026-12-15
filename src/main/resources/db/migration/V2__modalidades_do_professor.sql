-- Professor pode ter várias modalidades, cada uma com a sua graduação, experiência e equipe.
CREATE TABLE tatame.professor_modalidade (
    id UUID PRIMARY KEY,
    professor_id UUID NOT NULL REFERENCES tatame.professor_profiles (id) ON DELETE CASCADE,
    ordem INTEGER NOT NULL,
    modalidade VARCHAR(30) NOT NULL,
    -- Só para modalidade OUTRA: nome da arte em texto livre.
    nome_outra VARCHAR(60),
    -- Código do catálogo (ex.: AZUL, KYU_3); texto livre na OUTRA; nulo quando não há graduação.
    graduacao VARCHAR(60),
    tempo_experiencia_anos INTEGER NOT NULL,
    equipe_linhagem VARCHAR(255),
    cartel_vitorias INTEGER,
    cartel_derrotas INTEGER,
    cartel_empates INTEGER,
    titulos VARCHAR(500)
);

CREATE INDEX idx_professor_modalidade_professor_id ON tatame.professor_modalidade (professor_id);
CREATE INDEX idx_professor_modalidade_busca ON tatame.professor_modalidade (modalidade, graduacao);

-- Todo professor cadastrado até aqui é de Jiu-Jítsu: a faixa, a experiência e a equipe dele
-- viram a primeira modalidade. A antiga faixa "Coral" é a Vermelha e Preta da lista nova.
INSERT INTO tatame.professor_modalidade
    (id, professor_id, ordem, modalidade, graduacao, tempo_experiencia_anos, equipe_linhagem)
SELECT gen_random_uuid(), id, 0, 'JIU_JITSU',
       CASE faixa WHEN 'CORAL' THEN 'VERMELHA_E_PRETA' ELSE faixa END,
       tempo_experiencia_anos, NULLIF(TRIM(equipe_linhagem), '')
FROM tatame.professor_profiles;

-- As colunas antigas continuam sendo preenchidas (cópia do Jiu-Jítsu) para uma volta de versão
-- da API não quebrar, mas deixam de ser obrigatórias: professor só de Judô não tem faixa de Jiu-Jítsu.
-- Serão removidas numa migração futura.
ALTER TABLE tatame.professor_profiles ALTER COLUMN faixa DROP NOT NULL;
ALTER TABLE tatame.professor_profiles ALTER COLUMN tempo_experiencia_anos DROP NOT NULL;
