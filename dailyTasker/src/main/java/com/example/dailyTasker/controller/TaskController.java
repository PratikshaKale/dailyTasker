package com.example.dailyTasker.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.dailyTasker.Repository.TaskRepository;
import com.example.dailyTasker.model.Task;

@RestController
@RequestMapping("/api/tasks")
@CrossOrigin("*") // Allows your frontend (if you build one) to talk to the API
public class TaskController {
	
	@Autowired
	private TaskRepository repository;
	
	@GetMapping
	public List getAllTasks() {
		return repository.findAll();
	}
	
	@GetMapping("/pending")
	public List getPendingTasks() {
		return repository.findByCompletedFalse();
	}
	
	@PostMapping
	public Task createTask(@RequestBody Task task) {
		System.out.println("Received Title: " + task.getTitle()); // Check your console!
		if (task.getTitle() == null) {
	        throw new RuntimeException("JSON did not map to Java! Check @RequestBody");
	    }
		return repository.save(task);
	}
	
	@DeleteMapping("/{id}")
	public void deleteTask(@PathVariable Long id) {
		repository.deleteById(id);
	}

}
