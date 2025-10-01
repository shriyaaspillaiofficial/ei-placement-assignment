package models;

import java.time.LocalTime;
import java.time.format.DateTimeParseException;
import java.util.Objects;
import utils.AppLogger;

// Data Model/DTO
public class Task implements Comparable<Task> {
    private final String description;
    private final LocalTime startTime;
    private final LocalTime endTime;
    private final String priority;
    private boolean isCompleted;

    // Constructor validation for defensive programming (Gold Standard)
    public Task(String description, String startTimeStr, String endTimeStr, String priority) throws IllegalArgumentException, DateTimeParseException {
        if (description == null || description.trim().isEmpty()) {
            throw new IllegalArgumentException("Description cannot be empty.");
        }
        this.description = description;
        this.startTime = parseTime(startTimeStr);
        this.endTime = parseTime(endTimeStr);
        
        if (this.startTime.isAfter(this.endTime) || this.startTime.equals(this.endTime)) {
            throw new IllegalArgumentException("Start time must be strictly before end time.");
        }
        
        this.priority = priority; // Simple priority for demo
        this.isCompleted = false;
        AppLogger.getInstance().info("Task created: " + description);
    }

    // Helper method for time parsing and validation (Defensive Programming)
    private LocalTime parseTime(String timeStr) throws DateTimeParseException {
        try {
            // Uses HH:mm format as per problem statement examples (07:00, 25:00 - invalid time example)
            return LocalTime.parse(timeStr, java.time.format.DateTimeFormatter.ofPattern("HH:mm"));
        } catch (DateTimeParseException e) {
            throw new DateTimeParseException("Invalid time format. Use HH:mm (e.g., 09:30).", timeStr, e.getErrorIndex());
        }
    }

    // Getters
    public String getDescription() { return description; }
    public LocalTime getStartTime() { return startTime; }
    public LocalTime getEndTime() { return endTime; }
    public String getPriority() { return priority; }
    public boolean isCompleted() { return isCompleted; }

    // Setter for optional requirement
    public void markCompleted() {
        this.isCompleted = true;
        AppLogger.getInstance().info("Task marked completed: " + description);
    }

    // Mandatory Requirement: Validate overlap (Logic for ScheduleManager to use)
    public boolean overlapsWith(Task other) {
        // A task overlaps if its start time is before the other's end time, 
        // AND its end time is after the other's start time.
        // The check includes the boundary case where one ends exactly when the other begins (no conflict).
        return this.startTime.isBefore(other.endTime) && this.endTime.isAfter(other.startTime);
    }

    @Override
    public String toString() {
        String status = isCompleted ? "[COMPLETED]" : "[PENDING]";
        return String.format("%s-%s: %s [%s] %s", 
                             startTime, endTime, description, priority, status);
    }

    @Override
    public int compareTo(Task other) {
        return this.startTime.compareTo(other.startTime);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Task task = (Task) o;
        return Objects.equals(description, task.description);
    }

    @Override
    public int hashCode() {
        return Objects.hash(description);
    }
}