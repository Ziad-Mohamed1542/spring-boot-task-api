package com.ziad.rest_learn.task.controller;

import com.ziad.rest_learn.task.dto.CreateTaskRequest;
import com.ziad.rest_learn.task.dto.PatchTaskRequest;
import com.ziad.rest_learn.task.dto.TaskResponse;
import com.ziad.rest_learn.task.dto.UpdateTaskRequest;
import com.ziad.rest_learn.task.service.TaskService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping(path = "api/tasks")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @GetMapping
    public ResponseEntity<List<TaskResponse>> getAllTasks(
            @RequestParam(value = "completion-status", required = false) Boolean completed
    ) {
        if (completed == null){
            return ResponseEntity.ok(taskService.getAllTasks());
        }
        return ResponseEntity.ok(taskService.getTasksByCompletion(completed));

    }

    @GetMapping("/{id}")
    public ResponseEntity<TaskResponse> getTask(@PathVariable int id) {
        TaskResponse response =  taskService.getTaskById(id);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<TaskResponse> updateTask(
            @PathVariable int id,
            @Valid @RequestBody UpdateTaskRequest updateTaskRequest) {
        return ResponseEntity.ok(taskService.updateTask(id, updateTaskRequest));
    }
    @GetMapping(path = "paged")
    public ResponseEntity<Page<TaskResponse>> getPagedTaskSortedByTimeOfCompletion(
            @RequestParam int pageNumber,
            @RequestParam int size
    ) {
        return ResponseEntity.ok(taskService.getPagedTasks(pageNumber, size));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<TaskResponse> patchTask(
            @PathVariable int id,
            @Valid @RequestBody PatchTaskRequest patchTaskRequest) {
        return ResponseEntity.ok(taskService.patchTask(id, patchTaskRequest));
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTask(@PathVariable int id) {
        taskService.deleteTaskByid(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping
    public ResponseEntity<TaskResponse> createTask(@Valid @RequestBody CreateTaskRequest createTaskRequest) {
        return ResponseEntity.status(HttpStatus.CREATED).body(taskService.createTask(createTaskRequest));
    }

}
