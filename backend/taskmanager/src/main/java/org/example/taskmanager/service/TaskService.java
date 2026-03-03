package org.example.taskmanager.service;
import org.example.taskmanager.exception.TaskNotFoundException;
import org.example.taskmanager.model.Task;
import org.example.taskmanager.model.TaskStatus;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

@Service
public class TaskService {

    // In-memory storage
    private final Map<Long, Task> taskStore = new HashMap<>();

    // For auto-increment ID
    private final AtomicLong idGenerator = new AtomicLong(1);

    // 🔹 Get all tasks
    public List<Task> getAllTasks() {
        return new ArrayList<>(taskStore.values());
    }

    // 🔹 Get tasks by status
    public List<Task> getTasksByStatus(TaskStatus status) {
        return taskStore.values()
                .stream()
                .filter(task -> task.getStatus() == status)
                .collect(Collectors.toList());
    }

    // 🔹 Create task
    public Task createTask(Task task) {
        Long id = idGenerator.getAndIncrement();
        task.setId(id);
        taskStore.put(id, task);
        return task;
    }

    // 🔹 Update task
    public Task updateTask(Long id, Task updatedTask) {
        Task existingTask = taskStore.get(id);

        if (existingTask == null) {
            throw new TaskNotFoundException(id);
        }

        existingTask.setTitle(updatedTask.getTitle());
        existingTask.setDescription(updatedTask.getDescription());
        existingTask.setStatus(updatedTask.getStatus());
        existingTask.setAssignee(updatedTask.getAssignee());
        existingTask.setPriority(updatedTask.getPriority());
        existingTask.setDueDate(updatedTask.getDueDate());

        return existingTask;
    }

    // 🔹 Delete task
    public boolean deleteTask(Long id) {
        if (!taskStore.containsKey(id)) {
            throw new TaskNotFoundException(id);
        }
        taskStore.remove(id);
        return false;
    }

    // 🔹 Get task by id
    public Task getTaskById(Long id) {
        return taskStore.get(id);
    }
}
