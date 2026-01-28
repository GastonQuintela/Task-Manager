package com.taskmanager.taml.repository;

import com.taskmanager.taml.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskRepository extends JpaRepository<Task, Long> {

}
