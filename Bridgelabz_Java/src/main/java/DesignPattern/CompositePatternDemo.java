
package DesignPattern;

import java.util.ArrayList;
import java.util.List;

/*
 * Pattern 8: Composite Pattern
 * Treat individual employees and groups of employees uniformly.
 */

public class CompositePatternDemo {

    // Common Employee interface
    interface Employee {
        void showDetails();
    }

    // Developer class
    static class Developer implements Employee {

        private String name;
        private String position;

        public Developer(String name, String position) {
            this.name = name;
            this.position = position;
        }

        @Override
        public void showDetails() {
            System.out.println("Developer: " + name +
                    " | Position: " + position);
        }
    }

    // Manager class containing multiple employees
    static class Manager implements Employee {

        private String name;
        private List<Employee> employees = new ArrayList<>();

        public Manager(String name) {
            this.name = name;
        }

        // Add an employee
        public void add(Employee employee) {
            employees.add(employee);
        }

        // Remove an employee
        public void remove(Employee employee) {
            employees.remove(employee);
        }

        // Display manager and complete employee hierarchy
        @Override
        public void showDetails() {

            System.out.println("\nManager: " + name);

            for (Employee employee : employees) {
                employee.showDetails();
            }
        }
    }

    // Main method
    public static void main(String[] args) {

        // Create developers
        Developer developer1 =
                new Developer("Rahul", "Java Developer");

        Developer developer2 =
                new Developer("Priya", "Backend Developer");

        Developer developer3 =
                new Developer("Amit", "Frontend Developer");

        // Create managers
        Manager teamLead = new Manager("Anjali");

        Manager projectManager = new Manager("Vikram");

        // Add developers to team lead
        teamLead.add(developer1);
        teamLead.add(developer2);

        // Add team lead and another developer to project manager
        projectManager.add(teamLead);
        projectManager.add(developer3);

        // Display complete hierarchy
        System.out.println("Employee Hierarchy:");
        projectManager.showDetails();

        // Remove one developer
        System.out.println("\nAfter removing Rahul:");
        teamLead.remove(developer1);

        // Display updated hierarchy
        projectManager.showDetails();
    }
}
