package com.example.taskapp.model;

import java.time.LocalDate;

import org.hibernate.annotations.ManyToAny;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
//package com.example.taskapp.model;

import jakarta.persistence.*;

@Entity
public class AttachmentLink {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // ✅ Correct mapping: Many attachments can belong to ONE task
    @ManyToOne
    @JoinColumn(name = "task_id")
    private Task task;

    private String url;
    private String title;
    private String note;

    // --- Constructors ---
    public AttachmentLink() {
    }

    public AttachmentLink(Long id, Task task, String url, String title, String note) {
        this.id = id;
        this.task = task;
        this.url = url;
        this.title = title;
        this.note = note;
    }

    // --- Getters & Setters ---
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Task getTask() {
        return task;
    }

    public void setTask(Task task) {
        this.task = task;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getNote() {
        return note;
    }

    public void setNote(String note) {
        this.note = note;
    }
}
