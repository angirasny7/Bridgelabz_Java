
package DesignPattern;

/*
 * Pattern 14: Command Pattern
 * Execute light operations using command objects.
 */

public class CommandPatternDemo {

    // Command interface
    interface Command {
        void execute();
    }

    // Receiver class
    static class Light {

        public void turnOn() {
            System.out.println("Light is ON.");
        }

        public void turnOff() {
            System.out.println("Light is OFF.");
        }
    }

    // Command to turn ON the light
    static class LightOnCommand implements Command {

        private Light light;

        public LightOnCommand(Light light) {
            this.light = light;
        }

        @Override
        public void execute() {
            light.turnOn();
        }
    }

    // Command to turn OFF the light
    static class LightOffCommand implements Command {

        private Light light;

        public LightOffCommand(Light light) {
            this.light = light;
        }

        @Override
        public void execute() {
            light.turnOff();
        }
    }

    // Invoker class
    static class RemoteControl {

        private Command command;

        public void setCommand(Command command) {
            this.command = command;
        }

        public void pressButton() {
            if (command != null) {
                command.execute();
            } else {
                System.out.println("No command assigned.");
            }
        }
    }

    // Main method
    public static void main(String[] args) {

        // Create receiver
        Light light = new Light();

        // Create command objects
        Command lightOn = new LightOnCommand(light);
        Command lightOff = new LightOffCommand(light);

        // Create remote control
        RemoteControl remote = new RemoteControl();

        // Execute ON command
        remote.setCommand(lightOn);
        remote.pressButton();

        // Execute OFF command
        remote.setCommand(lightOff);
        remote.pressButton();
    }
}
