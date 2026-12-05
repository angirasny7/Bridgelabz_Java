
package DesignPattern;

/*
 * Pattern 1: Singleton Pattern
 * Ensures that only one Logger instance is created.
 */

public class Logger {

    // Single instance of Logger
    private static Logger instance;

    // Private constructor prevents object creation from outside
    private Logger() {
        System.out.println("Logger instance created.");
    }

    // Provides access to the single instance
    public static Logger getInstance() {

        if (instance == null) {
            instance = new Logger();
        }

        return instance;
    }

    // Displays log message
    public void log(String message) {
        System.out.println("LOG: " + message);
    }
}
