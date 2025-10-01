package utils;

// Custom exception for robust error handling (Gold Standard)
public class TaskConflictException extends Exception {
    public TaskConflictException(String message) {
        super(message);
    }
}