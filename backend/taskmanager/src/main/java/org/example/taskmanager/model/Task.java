package org.example.taskmanager.model;

import org.example.taskmanager.model.TaskStatus;

import java.time.LocalDate;

public class Task {

    private Long id;
    private String title;
    private String description;
    private TaskStatus status;
    private String assignee;
    private Priority priority;
    private LocalDate dueDate;

    // 🔹 No-argument constructor
    public Task() {
    }

    // 🔹 All-argument constructor
    public Task(Long id, String title, String description,
                TaskStatus status, String assignee,
                Priority priority, LocalDate dueDate) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.status = status;
        this.assignee = assignee;
        this.priority = priority;
        this.dueDate = dueDate;
    }

    // 🔹 Getters & Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public TaskStatus getStatus() {
        return status;
    }

    public void setStatus(TaskStatus status) {
        this.status = status;
    }

    public String getAssignee() {
        return assignee;
    }

    public void setAssignee(String assignee) {
        this.assignee = assignee;
    }

    public Priority getPriority() {
        return priority;
    }

    public void setPriority(Priority priority) {
        this.priority = priority;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }
}