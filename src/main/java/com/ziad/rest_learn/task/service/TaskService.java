package com.ziad.rest_learn.task.service;

import com.ziad.rest_learn.task.exception.TaskNotFoundException;
import com.ziad.rest_learn.task.dto.CreateTaskRequest;
import com.ziad.rest_learn.task.dto.PatchTaskRequest;
import com.ziad.rest_learn.task.dto.TaskResponse;
import com.ziad.rest_learn.task.dto.UpdateTaskRequest;
import com.ziad.rest_learn.task.entity.Task;
import com.ziad.rest_learn.task.repository.TaskRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class TaskService {
    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    @Transactional(readOnly = true)
    public List<TaskResponse> getAllTasks() {
        Sort sort = Sort.by(Sort.Direction.ASC, "timeOfCompletion");
        List<Task> tasks = taskRepository.findAll(sort);
        return tasks.stream().map(task -> new TaskResponse(
                        task.getId(),
                        task.getTitle(),
                        task.getTimeOfCompletion(),
                        task.isCompleted()
                        )
                )
                .toList();
    }

    @Transactional(readOnly = true)
    public TaskResponse getTaskById(int id) {
        Task task = taskRepository.findById(id).orElseThrow(()-> new TaskNotFoundException(id));
        return new TaskResponse(task.getId(), task.getTitle(), task.getTimeOfCompletion(), task.isCompleted());
    }

    @Transactional
    public TaskResponse createTask(CreateTaskRequest createTaskRequest) {
        Task task = Task.builder()
                .title(createTaskRequest.title())
                .timeOfCompletion(createTaskRequest.timeOfCompletion())
                .completed(createTaskRequest.completed())
                .build();
        Task savedTask = taskRepository.save(task);
        return new TaskResponse(
                savedTask.getId(),
                savedTask.getTitle(),
                savedTask.getTimeOfCompletion(),
                savedTask.isCompleted());
    }
    @Transactional
    public TaskResponse updateTask(int id, UpdateTaskRequest request) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new TaskNotFoundException(id));

        task.setTitle(request.title());
        task.setTimeOfCompletion(request.timeOfCompletion());
        task.setCompleted(request.completed());

        Task updatedTask = taskRepository.save(task);
        return new TaskResponse(
                updatedTask.getId(),
                updatedTask.getTitle(),
                updatedTask.getTimeOfCompletion(),
                updatedTask.isCompleted());
    }
    @Transactional
    public TaskResponse patchTask(int id, PatchTaskRequest request) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new TaskNotFoundException(id));

        if (request.title() != null) {
            task.setTitle(request.title());
        }
        if (request.timeOfCompletion() != null) {
            task.setTimeOfCompletion(request.timeOfCompletion());
        }
        if (request.completed() != null) {
            task.setCompleted(request.completed());
        }

        Task updatedTask = taskRepository.save(task);
        return new TaskResponse(
                updatedTask.getId(),
                updatedTask.getTitle(),
                updatedTask.getTimeOfCompletion(),
                updatedTask.isCompleted());
    }

    @Transactional
    public void deleteTaskByid(int id) {
        if(!taskRepository.existsById(id)) {
            throw new TaskNotFoundException(id);
        }
        taskRepository.deleteById(id);
    }

    @Transactional(readOnly = true)
    public List<TaskResponse> getTasksByCompletion(boolean completed) {

        List<Task> completedTasks = taskRepository.findByCompletionStatus(completed);

        return completedTasks.stream()
                .map(task -> new TaskResponse(task.getId(),
                        task.getTitle(),
                        task.getTimeOfCompletion(),
                        task.isCompleted()))
                .toList();
    }

    @Transactional(readOnly = true)
    public Page<TaskResponse> getPagedTasks(int pageNumber, int size) {
        Pageable pageable = PageRequest.of(
                pageNumber,
                size,
                Sort.by("timeOfCompletion").ascending()
        );
        return taskRepository.findAll(pageable)
                .map(task -> new TaskResponse(task.getId(),
                        task.getTitle(),
                        task.getTimeOfCompletion(),
                        task.isCompleted()));
    }

}
