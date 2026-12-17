package com.wimab.firstspringbootapp.repository;

import com.wimab.firstspringbootapp.entity.Task;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskRepository extends JpaRepository<Task, Long> {
}
