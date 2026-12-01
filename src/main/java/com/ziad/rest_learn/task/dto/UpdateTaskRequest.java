package com.ziad.rest_learn.task.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record UpdateTaskRequest(
        @NotBlank(message = "Title is required for full update")
        @Size(max = 100)
        String title,

        @Positive(message = "Time must be greater than 0")
        int timeOfCompletion,

        boolean completed
) {}
