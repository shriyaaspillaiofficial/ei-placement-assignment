// ConfigurationManager class uses the Singleton pattern
class ConfigurationManager {
    // 1. Private static variable to hold the single instance
    private static ConfigurationManager instance;
    private String logFilePath;

    // 2. Private constructor to prevent direct instantiation
    private ConfigurationManager() {
        // Initialize default configuration
        this.logFilePath = "/var/log/app.log";
        System.out.println("ConfigurationManager instance created. (Should happen only once)");
    }

    // 3. Public static method to provide the global access point
    public static ConfigurationManager getInstance() {
        // Double-check locking for thread safety (simple version for demo)
        if (instance == null) {
            // Lazy initialization
            instance = new ConfigurationManager();
        }
        return instance;
    }

    public String getLogFilePath() {
        return logFilePath;
    }

    public void setLogFilePath(String path) {
        this.logFilePath = path;
        System.out.println("Log path updated to: " + path);
    }
}

public class SingletonPatternDemo {
    public static void main(String[] args) {
        // Get the single instance for the first time
        ConfigurationManager config1 = ConfigurationManager.getInstance();
        System.out.println("Config 1 Log Path: " + config1.getLogFilePath());

        // Get the instance again from a different part of the application
        ConfigurationManager config2 = ConfigurationManager.getInstance();
        System.out.println("Config 2 Log Path: " + config2.getLogFilePath());

        // Prove that both variables point to the same object
        if (config1 == config2) {
            System.out.println("\nSUCCESS: Both references point to the same Singleton instance.");
        } else {
            System.out.println("\nFAILURE: Multiple instances were created.");
        }

        // Test state change
        config1.setLogFilePath("/new/path/data.log");
        System.out.println("Config 2 new Log Path: " + config2.getLogFilePath()); // Should reflect the change
    }
}