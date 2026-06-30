# Sessão 01 — 2026-06-30

## O que foi feito

### Bootstrap do projeto
- Projeto gerado no Spring Initializr: **Spring Boot 4.1.0, Java 25, Maven**
- Dependências adicionadas: Spring Web, Spring Data JPA, PostgreSQL Driver, Validation, Flyway Migration
- `docker-compose.yml` criado — Postgres 16 rodando em container na porta 5432
- `application.properties` configurado com conexão `jdbc:postgresql://localhost:5432/api_analise_credito`
- App sobe sem erros; Flyway inicializado e tabela `flyway_schema_history` criada no banco

### Primeira entidade
- `TipoCliente.java` — enum com valores `PF` e `PJ`
- `Cliente.java` — entidade JPA com os campos:

| Campo | Tipo | Observação |
|---|---|---|
| `id` | `Long` | `@Id` + `@GeneratedValue(strategy = IDENTITY)` — gerado pelo banco |
| `nomeCompleto` | `String` | |
| `documento` | `String` | CPF ou CNPJ |
| `tipoCliente` | `TipoCliente` | `@Enumerated(EnumType.STRING)` — armazena nome, não índice |
| `dataNascimento` | `LocalDate` | |
| `email` | `String` | |
| `telefone` | `String` | |

- Getters para todos os campos
- Setters para todos **exceto `id`** (gerenciado pelo Hibernate)

## Conceitos aprendidos

| Conceito | O que é |
|---|---|
| Spring Boot | Framework Java para APIs — equivalente ao FastAPI/Django no Python |
| Spring Initializr | Site (start.spring.io) para gerar o projeto com dependências |
| Maven Wrapper (`mvnw`) | Baixa e executa o Maven automaticamente — dispensa instalação global |
| `@Entity` | Marca a classe como tabela no banco (lida pelo Hibernate) |
| `@Id` | Marca o campo como chave primária (PK) |
| `@GeneratedValue(IDENTITY)` | Delega ao banco a geração automática do ID (SERIAL no Postgres) |
| `@Enumerated(EnumType.STRING)` | Salva o nome do enum (`"PF"`) em vez do índice (`0`) |
| Getters/Setters | Métodos para ler/escrever campos `private` |
| `enum` | Use quando um atributo tem valores fixos predefinidos |
| Flyway | Controle de versão do schema do banco — equivalente ao Alembic |
| HikariCP | Pool de conexões com o banco — gerenciado automaticamente pelo Spring |

## Próxima sessão

**Ponto de partida:** criar a migration Flyway que cria a tabela `clientes` no banco.

Arquivo a criar: `src/main/resources/db/migration/V1__create_table_clientes.sql`

Depois disso: **Repository → Service → Controller** para o CRUD de Cliente.

## Arquivos criados/modificados

```
docker-compose.yml
src/main/resources/application.properties
src/main/java/com/caiomachadodev/api_analise_credito/Cliente.java
src/main/java/com/caiomachadodev/api_analise_credito/TipoCliente.java
```
