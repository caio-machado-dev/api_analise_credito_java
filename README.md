# API de Análise de Crédito

API REST para análise de crédito inspirada em bureaus como SPC/Serasa. Projeto de aprendizado de Java e Spring Boot.

## Stack

- Java 25 + Spring Boot 4.1.0
- Spring Web, Spring Data JPA, Spring Security (fase 3)
- PostgreSQL + Flyway (migrations)
- Maven + Docker Compose

## Pré-requisitos

- JDK 25
- Docker + Docker Compose

## Como rodar

1. Suba o banco:
```bash
docker compose up -d
```

2. Configure as variáveis de ambiente na sua IDE:
```
DB_PASSWORD=sua_senha
```

3. Rode a aplicação pela IDE ou via Maven Wrapper:
```bash
./mvnw spring-boot:run
```

A API estará disponível em `http://localhost:8080`.

## Fases do projeto

1. **Fundação** — CRUD de Cliente e Dívida, DTOs, validações, tratamento de erro
2. **Regra de negócio** — cálculo de score de crédito, queries JPQL, problema N+1
3. **Segurança** — Spring Security + JWT, perfis CONSULTOR e ADMIN
4. **Maturidade** — paginação, OpenAPI/Swagger, testes JUnit 5 + Mockito
