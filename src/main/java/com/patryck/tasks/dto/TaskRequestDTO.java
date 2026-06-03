package com.patryck.tasks.dto;
import com.patryck.tasks.entity.Priority;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;
public record TaskRequestDTO(
    @NotBlank String title,
    String description,
    Priority priority,
    @NotBlank String assignedTo,
    LocalDate dueDate
) {}
