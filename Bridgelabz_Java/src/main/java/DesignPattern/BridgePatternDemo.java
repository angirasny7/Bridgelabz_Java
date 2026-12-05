
package DesignPattern;

/*
 * Pattern 7: Bridge Pattern
 * Separates Shape abstraction from Color implementation.
 */

public class BridgePatternDemo {

    // Color interface
    interface Color {
        void applyColor();
    }

    // Red color implementation
    static class Red implements Color {

        @Override
        public void applyColor() {
            System.out.println("Color: Red");
        }
    }

    // Blue color implementation
    static class Blue implements Color {

        @Override
        public void applyColor() {
            System.out.println("Color: Blue");
        }
    }

    // Abstract Shape class holding Color reference
    abstract static class Shape {

        protected Color color;

        public Shape(Color color) {
            this.color = color;
        }

        abstract void draw();
    }

    // Circle implementation
    static class Circle extends Shape {

        public Circle(Color color) {
            super(color);
        }

        @Override
        void draw() {
            System.out.print("Drawing Circle with ");
            color.applyColor();
        }
    }

    // Square implementation
    static class Square extends Shape {

        public Square(Color color) {
            super(color);
        }

        @Override
        void draw() {
            System.out.print("Drawing Square with ");
            color.applyColor();
        }
    }

    // Main method
    public static void main(String[] args) {

        // Combine different shapes and colors at runtime
        Shape redCircle = new Circle(new Red());
        Shape blueCircle = new Circle(new Blue());
        Shape redSquare = new Square(new Red());
        Shape blueSquare = new Square(new Blue());

        redCircle.draw();
        blueCircle.draw();
        redSquare.draw();
        blueSquare.draw();
    }
}
