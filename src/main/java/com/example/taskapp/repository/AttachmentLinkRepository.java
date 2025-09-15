package com.example.taskapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.taskapp.model.AttachmentLink;

import java.util.List;

public interface AttachmentLinkRepository extends JpaRepository<AttachmentLink, Long> {
 List<AttachmentLink> findByTaskId(Long taskId);
}


