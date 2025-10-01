package patterns.patterns;

import models.Task;
import patterns.ITaskObserver;
import utils.AppLogger;

// Observer Pattern: Concrete Observer (Can also be the Main UI class)
public class ConflictNotifier implements ITaskObserver {
    
    @Override
    public void onTaskConflict(Task newTask, Task existingTask) {
        String message = String.format("ATTENTION: New task '%s' conflicts with existing task '%s' (%s-%s).", 
                                        newTask.getDescription(), 
                                        existingTask.getDescription(), 
                                        existingTask.getStartTime(), 
                                        existingTask.getEndTime());
        AppLogger.getInstance().error(message);
        System.out.println("ALERT: " + message); // User-facing alert
    }

    @Override
    public void onTaskUpdate(String message) {
        // Used for general success/error notifications
        AppLogger.getInstance().info("Schedule Update: " + message);
    }
}