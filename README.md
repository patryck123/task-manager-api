# ✅ Task Manager API

Gerenciador de tarefas com prioridades, status e datas de vencimento.

## 📋 Sobre o Projeto

API para organizar tarefas pessoais ou de equipe. Cada tarefa tem título, descrição, prioridade (BAIXA, MÉDIA, ALTA, URGENTE) e status (TODO, IN_PROGRESS, DONE). Suporta filtros por status e prioridade.

## ✨ Funcionalidades

- ✅ Criar tarefas com título, descrição e prazo
- ✅ Definir prioridade: LOW, MEDIUM, HIGH, URGENT
- ✅ Atualizar status: TODO → IN_PROGRESS → DONE
- ✅ Filtrar tarefas por status
- ✅ Filtrar tarefas por prioridade
- ✅ Listar tarefas vencidas
- ✅ Excluir tarefas concluídas

## 🔗 Endpoints

| Método | Rota | Descrição |
|--------|------|-----------|
| GET | `/api/tasks` | Listar todas as tarefas |
| GET | `/api/tasks/{id}` | Buscar tarefa |
| GET | `/api/tasks?status=TODO` | Filtrar por status |
| GET | `/api/tasks?priority=HIGH` | Filtrar por prioridade |
| POST | `/api/tasks` | Criar tarefa |
| PUT | `/api/tasks/{id}` | Atualizar tarefa |
| PATCH | `/api/tasks/{id}/status` | Atualizar status |
| DELETE | `/api/tasks/{id}` | Excluir tarefa |

## 🛠️ Tecnologias

- Java 17 · Spring Boot 3.2 · MySQL · Maven · Lombok
