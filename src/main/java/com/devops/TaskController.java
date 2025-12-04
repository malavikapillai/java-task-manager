package com.devops;

import java.util.Scanner;
import java.util.List;

public class TaskController {

    private TaskService taskService = new TaskService();
    private Scanner scanner = new Scanner(System.in);

    public void start() {
        while (true) {
            System.out.println("\n===== TASK MANAGER =====");
            System.out.println("1. Add Task");
            System.out.println("2. View All Tasks");
            System.out.println("3. Complete Task");
            System.out.println("4. Delete Task");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // clear input

            switch (choice) {
                case 1:
                    addTask();
                    break;
                case 2:
                    listTasks();
                    break;
                case 3:
                    completeTask();
                    break;
                case 4:
                    deleteTask();
                    break;
                case 5:
                    System.out.println("Exiting...");
                    return;
                default:
                    System.out.println("Invalid option!");
            }
        }
    }

    private void addTask() {
        System.out.print("Enter task title: ");
        String title = scanner.nextLine();
        Task newTask = taskService.addTask(title);
        System.out.println("Added: " + newTask);
    }

    private void listTasks() {
        List<Task> tasks = taskService.getAllTasks();
        System.out.println("\n--- All Tasks ---");
        if (tasks.isEmpty()) {
            System.out.println("No tasks available.");
        } else {
            for (Task t : tasks) {
                System.out.println(t);
            }
        }
    }

    private void completeTask() {
        System.out.print("Enter task ID to mark complete: ");
        try {
            int id = Integer.parseInt(scanner.nextLine()); // use nextLine() and parseInt
            boolean success = taskService.completeTask(id);
            System.out.println(success ? "Task completed!" : "Task not found!");
        } catch (NumberFormatException e) {
            System.out.println("Invalid input! Please enter a number.");
        }
    }
    
    private void deleteTask() {
        System.out.print("Enter task ID to delete: ");
        try {
            int id = Integer.parseInt(scanner.nextLine()); // use nextLine() and parseInt
            boolean success = taskService.deleteTask(id);
            System.out.println(success ? "Task deleted!" : "Task not found!");
        } catch (NumberFormatException e) {
            System.out.println("Invalid input! Please enter a number.");
        }
    }
    
}
