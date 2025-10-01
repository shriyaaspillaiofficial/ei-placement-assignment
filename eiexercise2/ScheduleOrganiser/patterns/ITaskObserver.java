package patterns;

import models.Task;

// Observer Pattern: Observer Interface
public interface ITaskObserver {
    void onTaskConflict(Task newTask, Task existingTask);
    void onTaskUpdate(String message);
}