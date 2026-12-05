
package DesignPattern;

/*
 * Pattern 9: Decorator Pattern
 * Add extra features to coffee dynamically using decorators.
 */

public class DecoratorPatternDemo {

    // Coffee interface
    interface Coffee {
        double cost();
    }

    // Basic coffee implementation
    static class SimpleCoffee implements Coffee {

        @Override
        public double cost() {
            return 50.0;
        }
    }

    // Abstract decorator class
    abstract static class CoffeeDecorator implements Coffee {

        protected Coffee coffee;

        public CoffeeDecorator(Coffee coffee) {
            this.coffee = coffee;
        }

        @Override
        public abstract double cost();
    }

    // Milk decorator
    static class MilkDecorator extends CoffeeDecorator {

        public MilkDecorator(Coffee coffee) {
            super(coffee);
        }

        @Override
        public double cost() {
            return coffee.cost() + 10.0;
        }
    }

    // Sugar decorator
    static class SugarDecorator extends CoffeeDecorator {

        public SugarDecorator(Coffee coffee) {
            super(coffee);
        }

        @Override
        public double cost() {
            return coffee.cost() + 5.0;
        }
    }

    // Main method
    public static void main(String[] args) {

        // Create simple coffee
        Coffee simpleCoffee = new SimpleCoffee();

        System.out.println("Simple Coffee Cost: Rs. " +
                simpleCoffee.cost());

        // Add milk dynamically
        Coffee milkCoffee = new MilkDecorator(simpleCoffee);

        System.out.println("Coffee with Milk Cost: Rs. " +
                milkCoffee.cost());

        // Add sugar dynamically
        Coffee milkAndSugarCoffee =
                new SugarDecorator(milkCoffee);

        System.out.println("Coffee with Milk and Sugar Cost: Rs. " +
                milkAndSugarCoffee.cost());
    }
}
