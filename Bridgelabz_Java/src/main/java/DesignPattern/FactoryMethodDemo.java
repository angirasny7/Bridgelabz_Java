
package DesignPattern;

/*
 * Pattern 2: Factory Method Pattern
 * Create different shape objects using a factory method.
 */

public class FactoryMethodDemo {

    // Common interface
    interface Shape {
        void draw();
    }

    // Circle implementation
    static class Circle implements Shape {

        @Override
        public void draw() {
            System.out.println("Drawing Circle.");
        }
    }

    // Rectangle implementation
    static class Rectangle implements Shape {

        @Override
        public void draw() {
            System.out.println("Drawing Rectangle.");
        }
    }

    // Factory class
    static class ShapeFactory {

        public static Shape getShape(String type) {

            if (type == null) {
                return null;
            }

            if (type.equalsIgnoreCase("circle")) {
                return new Circle();
            }

            if (type.equalsIgnoreCase("rectangle")) {
                return new Rectangle();
            }

            return null;
        }
    }

    // Main method
    public static void main(String[] args) {

        Shape circle = ShapeFactory.getShape("circle");
        circle.draw();

        Shape rectangle = ShapeFactory.getShape("rectangle");
        rectangle.draw();
    }
}
