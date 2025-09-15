package com.example.taskapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.taskapp.model.Task;

public interface TaskRepository extends JpaRepository<Task, Long> {

}
