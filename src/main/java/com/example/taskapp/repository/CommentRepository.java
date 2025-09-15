package com.example.taskapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.taskapp.model.Comment;

import java.util.List;

public interface CommentRepository extends JpaRepository<Comment, Long> {
    List<Comment> findByTaskId(Long taskId);
}
