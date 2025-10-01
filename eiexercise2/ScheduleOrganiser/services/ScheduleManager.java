package services;

import models.Task;
import patterns.ITaskObserver;
import utils.AppLogger;
import utils.TaskConflictException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

// Singleton Pattern: ScheduleManager is the single instance (Mandatory Requirement)
// Observer Pattern: Acts as the Subject for conflict notification (Mandatory Requirement)
public final class ScheduleManager {
    private static ScheduleManager instance;
    private final List<Task> tasks;
    private final List<ITaskObserver> observers;

    private ScheduleManager() {
        this.tasks = new ArrayList<>();
        this.observers = new ArrayList<>();
        AppLogger.getInstance().info("ScheduleManager instance created.");
    }

    public static ScheduleManager getInstance() {
        if (instance == null) {
            // Simple thread-safe lazy initialization for the demo
            synchronized (ScheduleManager.class) {
                if (instance == null) {
                    instance = new ScheduleManager();
                }
            }
        }
        return instance;
    }

    // --- Observer Pattern Subject Methods ---
    public void registerObserver(ITaskObserver observer) {
        observers.add(observer);
    }
    
    // Not explicitly required but good practice
    public void removeObserver(ITaskObserver observer) {
        observers.remove(observer);
    }

    private void notifyConflict(Task newTask, Task existingTask) {
        for (ITaskObserver observer : observers) {
            observer.onTaskConflict(newTask, existingTask);
        }
    }

    private void notifyUpdate(String message) {
        for (ITaskObserver observer : observers) {
            observer.onTaskUpdate(message);
        }
    }

    // --- CRUD Operations (Mandatory Functional Requirements) ---

    // 1. Add Task (Create)
    public void addTask(Task newTask) throws TaskConflictException {
        // Mandatory Requirement: Validate that new tasks do not overlap
        for (Task existingTask : tasks) {
            if (newTask.overlapsWith(existingTask)) {
                notifyConflict(newTask, existingTask); // Notify observers
                throw new TaskConflictException(
                    String.format("Task conflicts with existing task \"%s\" (%s-%s).", 
                                  existingTask.getDescription(), 
                                  existingTask.getStartTime(), 
                                  existingTask.getEndTime()));
            }
        }

        // Defensive Programming: Check for duplicate description (simple check)
        if (tasks.stream().anyMatch(t -> t.getDescription().equals(newTask.getDescription()))) {
             throw new TaskConflictException(
                    String.format("A task with the description \"%s\" already exists.", newTask.getDescription()));
        }

        tasks.add(newTask);
        notifyUpdate("Task added successfully: " + newTask.getDescription());
    }

    // 2. Remove Task (Delete)
    public void removeTask(String description) throws TaskConflictException {
        Optional<Task> taskToRemove = tasks.stream()
                .filter(t -> t.getDescription().equalsIgnoreCase(description))
                .findFirst();

        if (taskToRemove.isPresent()) {
            tasks.remove(taskToRemove.get());
            notifyUpdate("Task removed successfully: " + description);
        } else {
            // Negative Case: Task not found
            throw new TaskConflictException(
                String.format("Error: Task \"%s\" not found.", description));
        }
    }

    // 3. View all tasks sorted by start time (Read)
    public List<Task> getAllTasksSorted() {
        // Create a copy to prevent external modification (Defensive Programming)
        List<Task> sortedTasks = new ArrayList<>(tasks);
        // Mandatory Requirement: Sort by start time (using Task's compareTo)
        Collections.sort(sortedTasks); 
        AppLogger.getInstance().info("Tasks list retrieved and sorted.");
        return sortedTasks;
    }
    
    // Optional Requirement: View tasks for a specific priority level
    public List<Task> getTasksByPriority(String priority) {
        List<Task> filteredTasks = new ArrayList<>();
        for (Task task : tasks) {
            if (task.getPriority().equalsIgnoreCase(priority)) {
                filteredTasks.add(task);
            }
        }
        Collections.sort(filteredTasks);
        AppLogger.getInstance().info("Tasks filtered by priority: " + priority);
        return filteredTasks;
    }
}