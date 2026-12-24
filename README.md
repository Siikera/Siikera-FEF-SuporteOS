# SuporteOS — Ordens de Serviço

API REST para gerenciamento de ordens de serviço de suporte técnico, desenvolvida como projeto acadêmico na FEF (UNIFEF), aplicando herança entre entidades e documentação com Swagger.

## Funcionalidades

CRUD completo, com validação e tratamento padronizado de erros, para:

- **Ordens de serviço** (`ServiceOrder`), com prioridade e status
- **Técnicos** (`Technician`) e **usuários** (`User`), modelados a partir de uma classe base `Person` (herança)
- **Produtos** e **grupos de produto**

A documentação interativa da API fica disponível via Swagger UI (springdoc-openapi).

## Tecnologias

- Java 17
- Spring Boot 3.3.3 (Web, Data JPA, Validation)
- PostgreSQL (perfil dev) e H2 (perfil test)
- springdoc-openapi (Swagger UI)
- Maven

## Como executar

Pré-requisito: JDK 17.

```bash
./mvnw spring-boot:run
```

## Estrutura do projeto

```
src/main/java/com/curso/
├── config/        # Configurações dos perfis dev/test e Swagger
├── domains/       # Entidades, DTOs e enums
├── repositories/  # Spring Data JPA
├── resources/     # Controllers REST e tratamento de exceções
└── services/      # Regras de negócio
```

## Autor

Mateus Tomaz Siqueira — [@Siikera](https://github.com/Siikera)
