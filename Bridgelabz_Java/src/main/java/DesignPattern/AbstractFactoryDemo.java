
package DesignPattern;

/*
 * Pattern 3: Abstract Factory Pattern
 * Creates families of related vehicles using factories.
 */

public class AbstractFactoryDemo {

    // Car interface
    interface Car {
        void assemble();
    }

    // Bike interface
    interface Bike {
        void assemble();
    }

    // Sedan implementation
    static class Sedan implements Car {

        @Override
        public void assemble() {
            System.out.println("Assembling Sedan Car.");
        }
    }

    // SUV implementation
    static class SUV implements Car {

        @Override
        public void assemble() {
            System.out.println("Assembling SUV Car.");
        }
    }

    // SportsBike implementation
    static class SportsBike implements Bike {

        @Override
        public void assemble() {
            System.out.println("Assembling Sports Bike.");
        }
    }

    // NormalBike implementation
    static class NormalBike implements Bike {

        @Override
        public void assemble() {
            System.out.println("Assembling Normal Bike.");
        }
    }

    // Abstract factory
    interface VehicleFactory {
        Car createCar();
        Bike createBike();
    }

    // Factory for cars
    static class CarFactory implements VehicleFactory {

        @Override
        public Car createCar() {
            return new Sedan();
        }

        @Override
        public Bike createBike() {
            return null;
        }
    }

    // Factory for bikes
    static class BikeFactory implements VehicleFactory {

        @Override
        public Car createCar() {
            return null;
        }

        @Override
        public Bike createBike() {
            return new SportsBike();
        }
    }

    // Main method
    public static void main(String[] args) {

        // Create vehicles using CarFactory
        VehicleFactory carFactory = new CarFactory();
        Car sedan = carFactory.createCar();
        sedan.assemble();

        // Create vehicles using BikeFactory
        VehicleFactory bikeFactory = new BikeFactory();
        Bike sportsBike = bikeFactory.createBike();
        sportsBike.assemble();
    }
}
