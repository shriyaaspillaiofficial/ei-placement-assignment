package patterns;

import models.Task;
import java.time.format.DateTimeParseException;

// Factory Pattern: Centralizes Task object creation
public class TaskFactory {
    // Factory method
    public static Task createTask(String description, String startTime, String endTime, String priority) 
            throws IllegalArgumentException, DateTimeParseException {
        
        // This is where customization or complex initialization would occur
        return new Task(description, startTime, endTime, priority);
    }
}