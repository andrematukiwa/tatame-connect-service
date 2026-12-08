# Tatame Connect Service

Marketplace de dois lados que conecta professores de jiu-jitsu a academias.
Cada `User` se especializa em um único perfil (`PROFESSOR` ou `ACADEMIA`,
imutável após a criação da conta).

Stack: Java 21, Spring Boot 4.0.4, Spring Security (JWT próprio, sem
Keycloak), Spring Data JPA, PostgreSQL (schema `tatame`), springdoc-openapi.

## Como subir localmente

1. Suba o Postgres local:

   ```bash
   docker-compose up -d
   ```

   Isso expõe o Postgres em `localhost:15433` (banco `tatame_connect`,
   usuário/senha `root`/`root`) e cria o schema `tatame`.

2. Rode a aplicação:

   ```bash
   mvn spring-boot:run -Dspring-boot.run.profiles=local
   ```

   A API sobe em `http://localhost:6890`. O Hibernate cria/atualiza as
   tabelas automaticamente (`ddl-auto: update`) — não há migrations
   nesta primeira versão.

3. Swagger UI: `http://localhost:6890/swagger-ui.html`

### Variáveis de ambiente úteis

| Variável | Padrão | Descrição |
|---|---|---|
| `JDBC_URL` | `jdbc:postgresql://localhost:15433/tatame_connect` | URL do Postgres |
| `DB_USER` / `DB_PASS` | `root` / `root` | Credenciais do Postgres |
| `JWT_SECRET` | obrigatório (o profile `local` define uma chave de desenvolvimento) | Secret HS256 do JWT, com ao menos 32 bytes |
| `JWT_EXPIRATION_MINUTES` | `1440` | Validade do token (minutos) |

## Autenticação

Não há Keycloak. A autenticação é feita com JWT próprio (HS256):

- `POST /api/tatame/auth/register` — cria a conta (`email`, `password`, `tipo`) e já devolve um token.
- `POST /api/tatame/auth/login` — devolve um token para uma conta existente.

Envie o token nas demais rotas via `Authorization: Bearer <token>`.

## Endpoints principais

| Recurso | Rota base | Observações |
|---|---|---|
| Auth | `/api/tatame/auth` | `register`, `login` — públicos |
| Perfil de professor | `/api/tatame/professores` | CRUD do próprio perfil + busca paginada (cidade, faixa mínima, especialidade, valor) |
| Perfil de academia | `/api/tatame/academias` | CRUD do próprio perfil + busca por cidade |
| Vagas | `/api/tatame/vagas` | Cria vaga (dispara matching de notificação), busca paginada com filtros, `PATCH /{id}/status` |
| Contratações | `/api/tatame/hirings` | Academia fecha a vaga escolhendo um professor |
| Avaliações | `/api/tatame/reviews` | Só a academia dona do `Hiring` pode avaliar |
| Conversas | `/api/tatame/conversations` | Início de conversa com gate de plano (3/mês no GRATUITO → 402) |
| Mensagens | `/api/tatame/conversations/{id}/messages` | Envio/listagem paginada |
| Favoritos | `/api/tatame/favorites` | N:N entre usuários |
| Notificações | `/api/tatame/notifications` | Listagem paginada + marcar como lida |
| Assinatura | `/api/tatame/subscriptions` | `POST /checkout` (mock, ativa na hora), `GET /me` |

Todo erro 4xx/5xx (exceto os tratados nativamente pelo Spring Security)
segue o formato padrão:

```json
{
  "timestamp": "2026-05-12T18:42:33-03:00",
  "status": 400,
  "error": "Bad Request",
  "message": "Request validation failed",
  "path": "/api/tatame/professores",
  "fields": { "cidade": "must not be blank" }
}
```
