
package DesignPattern;

/*
 * Pattern 5: Prototype Pattern
 * Create a copy of an existing Employee object using clone().
 */

public class PrototypePatternDemo {

    // Employee class implementing Cloneable
    static class Employee implements Cloneable {

        private int id;
        private String name;
        private String department;

        // Constructor
        public Employee(int id, String name, String department) {
            this.id = id;
            this.name = name;
            this.department = department;
        }

        // Override clone method
        @Override
        public Employee clone() {

            try {
                return (Employee) super.clone();
            } catch (CloneNotSupportedException e) {
                throw new RuntimeException("Cloning failed.", e);
            }
        }

        // Display employee details
        public void displayDetails() {
            System.out.println("Employee ID: " + id);
            System.out.println("Name: " + name);
            System.out.println("Department: " + department);
        }
    }

    // Main method
    public static void main(String[] args) {

        // Create original Employee object
        Employee original = new Employee(
                101, "Rahul", "Software Development"
        );

        // Clone the original object
        Employee cloned = original.clone();

        System.out.println("Original Employee:");
        original.displayDetails();

        System.out.println("\nCloned Employee:");
        cloned.displayDetails();

        // Verify both objects
        System.out.println("\nAre both objects same? " +
                (original == cloned));

        System.out.println("Do both objects have the same data? " +
                (original.id == cloned.id &&
                        original.name.equals(cloned.name) &&
                        original.department.equals(cloned.department)));
    }
}
