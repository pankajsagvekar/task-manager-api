package com.example.taskmanager.dto;

import com.example.taskmanager.model.Task.Status;
import jakarta.validation.constraints.NotBlank;

public record TaskDto(
        Long id,
        @NotBlank String title,
        String description,
        Status status) {}