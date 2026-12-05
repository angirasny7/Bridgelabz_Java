
package DesignPattern;

/*
 * Pattern 1: Demonstrate Singleton Pattern.
 * Verify that multiple calls return the same instance.
 */

public class SingletonPatternDemo {

    public static void main(String[] args) {

        // Get first Logger instance
        Logger logger1 = Logger.getInstance();

        logger1.log("Application started.");

        // Get second Logger instance
        Logger logger2 = Logger.getInstance();

        logger2.log("Application running.");

        // Compare both instances
        System.out.println(
                "Are both instances same? " + (logger1 == logger2)
        );
    }
}
