package com.ziad.rest_learn.task.dto;

import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record PatchTaskRequest(
        @Size(min = 1, message = "Title cannot be empty if provided")
        String title,

        @Positive(message = "Time must be greater than 0")
        Integer timeOfCompletion,

        Boolean completed
) {}
