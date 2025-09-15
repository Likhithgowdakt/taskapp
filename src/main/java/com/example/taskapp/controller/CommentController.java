package com.example.taskapp.controller;

import com.example.taskapp.model.Comment;
import com.example.taskapp.model.Task;
import com.example.taskapp.repository.CommentRepository;
import com.example.taskapp.repository.TaskRepository;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks/{taskId}/comments")
public class CommentController {

    private final CommentRepository commentRepository;
    private final TaskRepository taskRepository;

    public CommentController(CommentRepository commentRepository, TaskRepository taskRepository) {
        this.commentRepository = commentRepository;
        this.taskRepository = taskRepository;
    }

    // Get all comments for a task
    @GetMapping
    public List<Comment> getComments(@PathVariable Long taskId) {
        return commentRepository.findByTaskId(taskId);
    }

    // Add a comment to a task
    @PostMapping
    public Comment addComment(@PathVariable Long taskId, @RequestBody Comment comment) {
        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new RuntimeException("Task not found"));
        comment.setTask(task);
        return commentRepository.save(comment);
    }
}

