package com.example.board.service;

import com.example.board.dto.TaskRequest;
import com.example.board.dto.TaskResponse;

import java.util.List;

public interface TaskService {
    TaskResponse create(TaskRequest req);
    TaskResponse findById(Long id);
    List<TaskResponse> findAll();
    TaskResponse update(Long id, TaskRequest req);
    void delete(Long id);
}
