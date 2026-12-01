package com.ziad.rest_learn.task.dto;

public record TaskResponse(int id, String title, int timeOfCompletion, boolean completed) {
}
