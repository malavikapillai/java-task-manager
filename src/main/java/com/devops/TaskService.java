package com.devops;

import java.util.ArrayList;
import java.util.List;

public class TaskService {
    

    private List<Task> tasks = new ArrayList<>();
    private int nextId = 1;

    // Add a new task
    public Task addTask(String title) {
        Task newTask = new Task(nextId, title);
        tasks.add(newTask);
        nextId++;
        return newTask;
    }

    // Get all tasks
    public List<Task> getAllTasks() {
        return tasks;
    }

    // Mark task as completed
    public boolean completeTask(int id) {
        for (Task t : tasks) {
            if (t.getId() == id) {
                t.setCompleted(true);
                return true;
            }
        }
        return false;
    }

    // Delete a task
    public boolean deleteTask(int id) {
        return tasks.removeIf(t -> t.getId() == id);
    }
}
