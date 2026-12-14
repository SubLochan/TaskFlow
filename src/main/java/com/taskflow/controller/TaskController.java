package com.taskflow.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.taskflow.entity.Task;
import com.taskflow.service.TaskService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
//@RequestMapping("/api/tasks")
@RequiredArgsConstructor
public class TaskController {
	private final TaskService service;
	
	@GetMapping("/api/all")
	public List<Task> getAll(){
		return service.getAll();
	}
	
	@PostMapping("/api/new")
	public Task create( @Valid @RequestBody Task task) {
		return service.create(task);
	}
	
	@PutMapping("/api/{id}")
	public Task update(@PathVariable Long id,@Valid @RequestBody Task task) {
		return service.update(id, task);
	}
	
	@DeleteMapping("/api/{id}")
	public void delete(@PathVariable Long id) {
		service.delete(id);
	}
	
	@GetMapping("/api/{id}")
	public Task getById(@PathVariable Long id) {
		return service.getById(id);
	}
}
