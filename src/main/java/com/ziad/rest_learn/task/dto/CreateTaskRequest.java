package com.ziad.rest_learn.task.dto;

import jakarta.validation.constraints.*;

public record CreateTaskRequest(
        @NotBlank(message = "title can't be null!")
        @Size(min = 10, max = 200, message = "size must be between 10-200 characters")
        String title,

        @Positive(message = "time must be greater that 0!")
        int timeOfCompletion,

        boolean completed
) {
}
