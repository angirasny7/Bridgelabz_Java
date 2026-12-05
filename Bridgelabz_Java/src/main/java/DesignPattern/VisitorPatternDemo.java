
package DesignPattern;

/*
 * Pattern 23: Visitor Pattern
 * Calculate prices of different items using a visitor.
 */

public class VisitorPatternDemo {

    // Item interface
    interface Item {
        double accept(Visitor visitor);
    }

    // Book class
    static class Book implements Item {

        private String name;
        private double price;

        public Book(String name, double price) {
            this.name = name;
            this.price = price;
        }

        public String getName() {
            return name;
        }

        public double getPrice() {
            return price;
        }

        @Override
        public double accept(Visitor visitor) {
            return visitor.visit(this);
        }
    }

    // Electronics class
    static class Electronics implements Item {

        private String name;
        private double price;

        public Electronics(String name, double price) {
            this.name = name;
            this.price = price;
        }

        public String getName() {
            return name;
        }

        public double getPrice() {
            return price;
        }

        @Override
        public double accept(Visitor visitor) {
            return visitor.visit(this);
        }
    }

    // Visitor interface
    interface Visitor {
        double visit(Book book);
        double visit(Electronics electronics);
    }

    // Concrete visitor for calculating prices
    static class PriceCalculatorVisitor implements Visitor {

        @Override
        public double visit(Book book) {

            System.out.println(
                    "Book: " + book.getName()
                            + " | Price: Rs. " + book.getPrice()
            );

            return book.getPrice();
        }

        @Override
        public double visit(Electronics electronics) {

            System.out.println(
                    "Electronics: " + electronics.getName()
                            + " | Price: Rs. " + electronics.getPrice()
            );

            return electronics.getPrice();
        }
    }

    // Main method
    public static void main(String[] args) {

        // Create items
        Item book = new Book("Java Programming", 500);
        Item laptop = new Electronics("Laptop", 50000);
        Item headphones = new Electronics("Headphones", 2000);

        // Create visitor
        Visitor priceCalculator = new PriceCalculatorVisitor();

        // Calculate individual prices
        double bookPrice = book.accept(priceCalculator);
        double laptopPrice = laptop.accept(priceCalculator);
        double headphonePrice = headphones.accept(priceCalculator);

        // Calculate total price
        double totalPrice = bookPrice + laptopPrice + headphonePrice;

        System.out.println("----------------------------");
        System.out.println("Total Price: Rs. " + totalPrice);
    }
}
