package utils;

import java.time.LocalDateTime;

// Singleton Pattern: Ensures only one instance for centralized logging (Gold Standard)
public final class AppLogger {
    private static final AppLogger INSTANCE = new AppLogger();

    private AppLogger() {
        // Private constructor prevents direct instantiation
        System.out.println("[SYSTEM] Logger initialized.");
    }

    public static AppLogger getInstance() {
        return INSTANCE;
    }

    public void log(String level, String message) {
        String timestamp = LocalDateTime.now().format(java.time.format.DateTimeFormatter.ofPattern("HH:mm:ss"));
        System.out.printf("[%s] [%s] %s\n", timestamp, level.toUpperCase(), message);
        // In a real app, this would write to a log file or database
    }

    public void info(String message) {
        log("INFO", message);
    }

    public void error(String message) {
        log("ERROR", message);
    }
}