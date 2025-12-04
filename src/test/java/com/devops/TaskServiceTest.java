package com.devops;

import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;
import org.junit.Before;
import org.junit.Test;

public class TaskServiceTest {

    private TaskService taskService;

    @Before
    public void setUp() {
        taskService = new TaskService();
    }

    @Test
    public void testAddTask() {
        Task t = taskService.addTask("Test Task");
        assertNotNull(t);
        assertEquals("Test Task", t.getTitle());
    }

    @Test
    public void testGetAllTasks() {
        taskService.addTask("Task 1");
        taskService.addTask("Task 2");
        List<Task> tasks = taskService.getAllTasks();
        assertEquals(2, tasks.size());
    }

    @Test
    public void testCompleteTask() {
        Task t = taskService.addTask("Incomplete Task");
        boolean result = taskService.completeTask(t.getId());
        assertTrue(result);
        assertTrue(taskService.getAllTasks().get(0).isCompleted());
    }

    @Test
    public void testDeleteTask() {
        Task t = taskService.addTask("Delete Task");
        boolean result = taskService.deleteTask(t.getId());
        assertTrue(result);
        assertEquals(0, taskService.getAllTasks().size());
    }
}
