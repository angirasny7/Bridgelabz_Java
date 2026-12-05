
package DesignPattern;

/*
 * Pattern 13: Chain of Responsibility Pattern
 * Passes a request through TeamLead, Manager, and HR handlers.
 */

public class ChainOfResponsibilityDemo {

    // Abstract Handler class
    abstract static class Handler {

        protected Handler nextHandler;

        // Set the next handler in the chain
        public void setNextHandler(Handler nextHandler) {
            this.nextHandler = nextHandler;
        }

        // Process request or pass it to the next handler
        public abstract void handleRequest(int leaveDays);
    }

    // TeamLead handler
    static class TeamLead extends Handler {

        @Override
        public void handleRequest(int leaveDays) {

            if (leaveDays <= 2) {
                System.out.println(
                        "Team Lead approved " + leaveDays + " days leave."
                );
            } else if (nextHandler != null) {
                nextHandler.handleRequest(leaveDays);
            }
        }
    }

    // Manager handler
    static class Manager extends Handler {

        @Override
        public void handleRequest(int leaveDays) {

            if (leaveDays <= 5) {
                System.out.println(
                        "Manager approved " + leaveDays + " days leave."
                );
            } else if (nextHandler != null) {
                nextHandler.handleRequest(leaveDays);
            }
        }
    }

    // HR handler
    static class HR extends Handler {

        @Override
        public void handleRequest(int leaveDays) {

            if (leaveDays <= 10) {
                System.out.println(
                        "HR approved " + leaveDays + " days leave."
                );
            } else {
                System.out.println(
                        "Leave request of " + leaveDays +
                                " days cannot be approved."
                );
            }
        }
    }

    // Main method
    public static void main(String[] args) {

        // Create handlers
        Handler teamLead = new TeamLead();
        Handler manager = new Manager();
        Handler hr = new HR();

        // Set up the chain
        teamLead.setNextHandler(manager);
        manager.setNextHandler(hr);

        // Pass requests through the chain
        System.out.println("Leave Approval Requests:");

        teamLead.handleRequest(2);
        teamLead.handleRequest(4);
        teamLead.handleRequest(8);
        teamLead.handleRequest(15);
    }
}
