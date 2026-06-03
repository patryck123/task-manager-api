package com.patryck.tasks.controller;
import com.patryck.tasks.dto.TaskRequestDTO;
import com.patryck.tasks.entity.*;
import com.patryck.tasks.service.TaskService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController @RequestMapping("/api/tasks") @RequiredArgsConstructor
@Tag(name = "Tarefas", description = "Gerenciamento de tarefas e projetos")
public class TaskController {
    private final TaskService taskService;
    @PostMapping @Operation(summary = "Criar tarefa")
    public ResponseEntity<Task> create(@Valid @RequestBody TaskRequestDTO dto) { return ResponseEntity.status(HttpStatus.CREATED).body(taskService.create(dto)); }
    @GetMapping @Operation(summary = "Listar todas as tarefas")
    public ResponseEntity<List<Task>> findAll() { return ResponseEntity.ok(taskService.findAll()); }
    @GetMapping("/{id}") @Operation(summary = "Buscar tarefa por ID")
    public ResponseEntity<Task> findById(@PathVariable Long id) { return ResponseEntity.ok(taskService.findById(id)); }
    @GetMapping("/status/{status}") @Operation(summary = "Filtrar por status")
    public ResponseEntity<List<Task>> findByStatus(@PathVariable TaskStatus status) { return ResponseEntity.ok(taskService.findByStatus(status)); }
    @GetMapping("/assignee/{name}") @Operation(summary = "Filtrar por responsável")
    public ResponseEntity<List<Task>> findByAssignee(@PathVariable String name) { return ResponseEntity.ok(taskService.findByAssignee(name)); }
    @PatchMapping("/{id}/status") @Operation(summary = "Atualizar status")
    public ResponseEntity<Task> updateStatus(@PathVariable Long id, @RequestParam TaskStatus status) { return ResponseEntity.ok(taskService.updateStatus(id, status)); }
    @DeleteMapping("/{id}") @Operation(summary = "Excluir tarefa")
    public ResponseEntity<Void> delete(@PathVariable Long id) { taskService.delete(id); return ResponseEntity.noContent().build(); }
}
