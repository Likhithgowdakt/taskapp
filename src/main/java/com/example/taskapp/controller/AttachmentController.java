package com.example.taskapp.controller;


import com.example.taskapp.model.AttachmentLink;
import com.example.taskapp.model.Task;
import com.example.taskapp.repository.AttachmentLinkRepository;
import com.example.taskapp.repository.TaskRepository;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks/{taskId}/attachments")
public class AttachmentController {

    private final AttachmentLinkRepository attachmentRepository;
    private final TaskRepository taskRepository;

    public AttachmentController(AttachmentLinkRepository attachmentRepository, TaskRepository taskRepository) {
        this.attachmentRepository = attachmentRepository;
        this.taskRepository = taskRepository;
    }

    // Get all attachments for a task
    @GetMapping
    public List<AttachmentLink> getAttachments(@PathVariable Long taskId) {
        return attachmentRepository.findByTaskId(taskId);
    }

    // Add attachment to a task
    @PostMapping
    public AttachmentLink addAttachment(@PathVariable Long taskId, @RequestBody AttachmentLink attachment) {
        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new RuntimeException("Task not found"));
        attachment.setTask(task);
        return attachmentRepository.save(attachment);
    }
}

