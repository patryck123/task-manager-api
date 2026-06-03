# Task Manager API

API REST para gerenciamento de tarefas com prioridades, status e atribuição por responsável. Ideal para times ágeis que precisam rastrear atividades e sprints.

## Tecnologias
- Java 17 · Spring Boot 3.2 · Spring Data JPA · MySQL · Maven · Swagger/OpenAPI

## Funcionalidades
- CRUD completo de tarefas
- Prioridades: LOW, MEDIUM, HIGH, CRITICAL
- Status: TODO → IN_PROGRESS → IN_REVIEW → DONE
- Filtros por status, prioridade e responsável
- Validação de dados com Bean Validation

## Como Executar
```bash
# Configure MySQL e rode:
mvn spring-boot:run
# Acesse: http://localhost:8084/swagger-ui.html
```

## Autor
**Patryck Martins Langsdorff** — Java Back End Developer Junior
[![LinkedIn](https://img.shields.io/badge/LinkedIn-blue)](https://www.linkedin.com/in/patryck-martins-langsdorff)
