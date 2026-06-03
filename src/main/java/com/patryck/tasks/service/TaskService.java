package com.patryck.tasks.service;
import com.patryck.tasks.dto.TaskRequestDTO;
import com.patryck.tasks.entity.*;
import com.patryck.tasks.repository.TaskRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
@Service @RequiredArgsConstructor
public class TaskService {
    private final TaskRepository taskRepository;
    @Transactional
    public Task create(TaskRequestDTO dto) {
        return taskRepository.save(Task.builder().title(dto.title()).description(dto.description())
            .priority(dto.priority() != null ? dto.priority() : Priority.MEDIUM)
            .assignedTo(dto.assignedTo()).dueDate(dto.dueDate()).build());
    }
    public List<Task> findAll() { return taskRepository.findAll(); }
    public Task findById(Long id) { return taskRepository.findById(id).orElseThrow(() -> new RuntimeException("Tarefa não encontrada: " + id)); }
    public List<Task> findByStatus(TaskStatus status) { return taskRepository.findByStatus(status); }
    public List<Task> findByAssignee(String assignee) { return taskRepository.findByAssignedTo(assignee); }
    @Transactional
    public Task updateStatus(Long id, TaskStatus status) { Task t = findById(id); t.setStatus(status); return taskRepository.save(t); }
    @Transactional
    public void delete(Long id) { if (!taskRepository.existsById(id)) throw new RuntimeException("Tarefa não encontrada"); taskRepository.deleteById(id); }
}
