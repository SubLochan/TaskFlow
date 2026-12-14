package com.taskflow.service;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

import com.taskflow.repository.TaskRepository;
import com.taskflow.entity.Task;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TaskService {
	private final TaskRepository repo;
	
	public List<Task> getAll() {
		return repo.findAll();
	}
	
	public Task create(Task task) {
		return repo.save(task);
	}
	
	public Task update(Long id, Task task) {
		Task existing = repo.findById(id)
	            .orElseThrow(() -> new ResponseStatusException(
	                    HttpStatus.NOT_FOUND, "Task not found"));

	    existing.setTitle(task.getTitle());
	    existing.setDescription(task.getDescription());
	    existing.setStatus(task.getStatus());

	    return repo.save(existing);
	}
	
	public void delete(Long id) {
		 repo.deleteById(id);
	}
	
	public Task getById(Long id) {
		return repo.getById(id);
	}
}
