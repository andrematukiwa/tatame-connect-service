# Tatame Connect — API

API REST que conecta **professores de jiu-jitsu** a **academias** que precisam de professores. O professor cria um perfil com faixa, especialidades, disponibilidade e valor pretendido; a academia busca professores com filtros e vê o perfil completo, incluindo foto e certificado de graduação.

Front-end em Angular: [tatame-connect-web](https://github.com/andrematukiwa/tatame-connect-web).

## Stack

| | |
|---|---|
| Linguagem | Java 21 |
| Framework | Spring Boot 4 (Web, Data JPA, Validation, Security) |
| Autenticação | JWT stateless (jjwt) com senhas em BCrypt e autorização por perfil (`PROFESSOR` / `ACADEMIA`) |
| Banco | PostgreSQL 16 |
| Arquivos | Amazon S3 (AWS SDK v2); localmente, LocalStack |
| Documentação | OpenAPI + Swagger UI (springdoc) |
| Testes | JUnit 5, Mockito, Spring Security Test |
| Infra | Docker (build multi-stage) e Docker Compose |

## Funcionalidades

- **Cadastro e login** de professores e academias, com token JWT devolvido no cadastro e no login.
- **Perfil do professor:** faixa (branca a coral), equipe/linhagem, tempo de experiência, especialidades (infantil, adulto, feminino, competição, defesa pessoal, no-gi, aulas particulares), dias e períodos disponíveis, tipo de cobrança e valor pretendido.
- **Perfil da academia:** tipo de espaço (academia, centro de treinamento, escola, condomínio, clube, empresa), responsável, cidade, bairro e WhatsApp.
- **Busca de professores** (só para academias), com filtros combináveis por cidade, faixa, especialidade, dia da semana, período e faixa de valor, e resultado paginado. Os filtros são montados com JPA Specifications.
- **Upload de arquivos** para o S3: foto de perfil (JPEG/PNG) e certificado de graduação (JPEG/PNG/PDF), com limite de 5 MB.
- **Erros padronizados:** um `@RestControllerAdvice` converte as exceções de negócio numa resposta única (`ApiErrorResponse`).

## Endpoints

| Método | Rota | Acesso | Descrição |
|---|---|---|---|
| POST | `/auth/login` | público | Login; devolve o JWT |
| POST | `/professores/signup` | público | Cadastro de professor |
| POST | `/academias/signup` | público | Cadastro de academia |
| GET | `/professores/me` | professor | Perfil do professor logado |
| PUT | `/professores/me` | professor | Atualiza o perfil |
| POST | `/professores/me/foto` | professor | Envia a foto de perfil |
| POST | `/professores/me/certificado` | professor | Envia o certificado de graduação |
| GET | `/professores` | academia | Busca paginada com filtros |
| GET | `/professores/{id}` | academia | Perfil de um professor |
| GET | `/academias/me` | academia | Perfil da academia logada |
| PUT | `/academias/me` | academia | Atualiza o perfil |
| POST | `/academias/me/foto` | academia | Envia a foto da academia |

O contrato completo está no Swagger UI: `http://localhost:8081/swagger-ui.html`.

## Como executar

Pré-requisitos: Docker, Java 21 e Maven.

1. Suba a infraestrutura local (PostgreSQL, LocalStack com os buckets `tatame-photos` e `tatame-private` e RabbitMQ):

   ```bash
   docker compose -f setup/docker-compose.yml up -d
   ```

   O schema do banco é criado pelo script `setup/db/dumps/V_01_schema.sql` na primeira subida do PostgreSQL.

2. Rode a API com o profile `local`:

   ```bash
   mvn spring-boot:run -Dspring-boot.run.profiles=local
   ```

3. Acesse `http://localhost:8081/swagger-ui.html`, cadastre uma academia ou um professor e use o token devolvido no botão **Authorize**.

### Variáveis de ambiente

Fora do profile `local`, a configuração vem de variáveis de ambiente:

| Variável | Descrição |
|---|---|
| `PORT` | Porta HTTP (padrão `8081`) |
| `JDBC_URL`, `DB_USER`, `DB_PASS` | Conexão com o PostgreSQL |
| `DB_HOST`, `DB_PORT`, `DB_NAME` | Alternativa ao `JDBC_URL`: a URL é montada com eles quando `JDBC_URL` não existe |
| `JWT_SECRET` | Chave de assinatura do JWT |
| `JWT_EXPIRATION_MINUTES` | Validade do token (padrão 7 dias) |
| `S3_ENDPOINT`, `S3_REGION`, `S3_ACCESS_KEY`, `S3_SECRET_KEY`, `S3_BUCKET` | Storage S3 ou compatível |
| `S3_PUBLIC_BASE_URL` | URL pública usada nos links dos arquivos |
| `S3_PRIVATE_BUCKET` | Bucket privado dos certificados (padrão `tatame-private`), lido só por URL assinada |
| `S3_PRESIGNED_URL_MINUTES` | Validade da URL assinada do certificado (padrão 15) |
| `CORS_ALLOWED_ORIGINS` | Origens liberadas para o front-end |

### Docker

```bash
docker build -t tatame-connect-service .
```

## Esteira (CI/CD)

O workflow `.github/workflows/ci-cd.yml` roda em todo pull request e em todo push na `master`:

1. **Testes e build**: `mvn verify` e build da imagem Docker.
2. **Deploy no ambiente de teste** (só na `master`, depois dos testes): chama o deploy hook do Render, que faz o build pelo `Dockerfile`.

### Configurar o ambiente de teste (uma vez)

1. No Render, crie os recursos pelo Blueprint: **New > Blueprint**, aponte para este repositório e ele lê o `render.yaml` (API Docker + PostgreSQL, plano gratuito).
2. Preencha no painel as variáveis marcadas como manuais: `S3_*` (ex.: Cloudflare R2, com um bucket público para fotos e um privado para certificados) e `CORS_ALLOWED_ORIGINS` (domínio do front na Vercel).
3. Crie o schema no banco uma vez, pela *External Database URL* do Render:

   ```bash
   psql "<EXTERNAL_DATABASE_URL>" -f setup/db/dumps/V_01_schema.sql
   ```

4. Em **Settings > Deploy Hook** do serviço no Render, copie a URL. No GitHub, em **Settings > Environments**, crie o ambiente `teste` com o segredo `RENDER_DEPLOY_HOOK_URL` (essa URL) e a variável `API_URL` (URL pública da API).

Sem o segredo, o job de deploy só avisa e termina sem erro.

## Testes

```bash
mvn test
```

33 testes cobrem os serviços de professor, academia e autenticação, a geração e validação do JWT, o filtro de autenticação e os controllers.

## Estrutura

O código é organizado por feature; cada uma tem suas camadas:

```
src/main/java/com/tatame/connect/
├── config/          segurança, CORS, S3
├── exception/       exceções base e handler global
└── feature/
    ├── auth/        login, JWT, usuários
    ├── professor/   perfil, busca com Specifications, uploads
    ├── academia/    perfil e uploads
    └── storage/     abstração do S3 (StorageService)
```

Dentro de cada feature: `controller`, `service` (interface + `impl`), `repository` (+ `entity`), `model` (`dto` e `domain`), `converter` e `exception`.

## Próximos passos

- Publicar eventos de domínio no RabbitMQ (dependência e container já configurados, ainda sem uso).
- Migrations versionadas com Flyway no lugar do script de inicialização.
