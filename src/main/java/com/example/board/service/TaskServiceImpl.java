package com.example.board.service;

import com.example.board.dto.TaskRequest;
import com.example.board.dto.TaskResponse;
import com.example.board.model.Task;
import com.example.board.repository.TaskRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class TaskServiceImpl implements TaskService {

    private final TaskRepository repo;

    public TaskServiceImpl(TaskRepository repo) {
        this.repo = repo;
    }

    private TaskResponse toResponse(Task t) {
        TaskResponse r = new TaskResponse();
        r.setId(t.getId());
        r.setTitle(t.getTitle());
        r.setDescription(t.getDescription());
        r.setStatus(t.getStatus());
        r.setCreatedAt(t.getCreatedAt());
        r.setUpdatedAt(t.getUpdatedAt());
        return r;
    }

    private void applyRequestToEntity(Task t, TaskRequest req) {
        if (req.getTitle() != null) t.setTitle(req.getTitle());
        if (req.getDescription() != null) t.setDescription(req.getDescription());
        if (req.getStatus() != null) t.setStatus(req.getStatus());
    }

    @Override
    public TaskResponse create(TaskRequest req) {
        Task t = new Task();
        applyRequestToEntity(t, req);
        Task saved = repo.save(t);
        return toResponse(saved);
    }

    @Override
    public TaskResponse findById(Long id) {
        Task t = repo.findById(id).orElseThrow(() -> new RuntimeException("Task not found: " + id));
        return toResponse(t);
    }

    @Override
    public List<TaskResponse> findAll() {
        return repo.findAll().stream().map(this::toResponse).collect(Collectors.toList());
    }

    @Override
    public TaskResponse update(Long id, TaskRequest req) {
        Task t = repo.findById(id).orElseThrow(() -> new RuntimeException("Task not found: " + id));
        applyRequestToEntity(t, req);
        Task saved = repo.save(t);
        return toResponse(saved);
    }

    @Override
    public void delete(Long id) {
        repo.deleteById(id);
    }
}
