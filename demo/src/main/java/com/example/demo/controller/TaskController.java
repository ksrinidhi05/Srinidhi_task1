package com.example.demo.controller;

import com.example.demo.model.Task;
import com.example.demo.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/tasks")
public class TaskController {

    @Autowired
    private TaskRepository taskRepository;

    // PUT endpoint to create a task [cite: 67]
    @PutMapping
    public ResponseEntity<Task> createTask(@RequestBody Task task) {
        // Basic validation to prevent unsafe commands
        if (task.getCommand() != null && (task.getCommand().contains("rm ") || task.getCommand().contains("sudo"))) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
        Task savedTask = taskRepository.save(task);
        return ResponseEntity.ok(savedTask);
    }

    // GET endpoint to find tasks [cite: 65]
    @GetMapping
    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    // GET endpoint to find a single task by its ID [cite: 66]
    @GetMapping("/{id}")
    public ResponseEntity<Task> getTaskById(@PathVariable String id) {
        Optional<Task> task = taskRepository.findById(id);
        return task.map(ResponseEntity::ok)
                   .orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND).build());
    }

    // GET endpoint to find tasks by name [cite: 74]
    @GetMapping("/findByName/{name}")
    public ResponseEntity<List<Task>> getTasksByName(@PathVariable String name) {
        List<Task> tasks = taskRepository.findByNameContaining(name);
        if (tasks.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build(); // [cite: 76]
        }
        return ResponseEntity.ok(tasks);
    }

    // DELETE endpoint to remove a task [cite: 73]
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteTask(@PathVariable String id) {
        if (!taskRepository.existsById(id)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Task not found with id: " + id);
        }
        taskRepository.deleteById(id);
        return ResponseEntity.ok("Task deleted successfully with id: " + id);
    }
}