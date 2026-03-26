package com.example.dailyTasker.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.dailyTasker.model.Task;

public interface TaskRepository extends JpaRepository<Task, Long> {

	
	// Custom query: Finds only tasks that aren't finished
    List<Task> findByCompletedFalse();
}
