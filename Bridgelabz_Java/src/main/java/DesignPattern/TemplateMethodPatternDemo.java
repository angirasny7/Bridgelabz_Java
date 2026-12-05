
package DesignPattern;

/*
 * Pattern 22: Template Method Pattern
 * Define the steps of an order process and allow subclasses
 * to customize specific steps.
 */

public class TemplateMethodPatternDemo {

    // Abstract class defining the template
    abstract static class OrderProcess {

        // Template method
        public final void processOrder() {
            selectItem();
            makePayment();
            deliverOrder();
        }

        // Common step
        void selectItem() {
            System.out.println("Item selected.");
        }

        // Steps implemented by subclasses
        abstract void makePayment();

        abstract void deliverOrder();
    }

    // Online order process
    static class OnlineOrder extends OrderProcess {

        @Override
        void makePayment() {
            System.out.println("Payment completed using UPI.");
        }

        @Override
        void deliverOrder() {
            System.out.println("Order delivered to home.");
        }
    }

    // Store order process
    static class StoreOrder extends OrderProcess {

        @Override
        void makePayment() {
            System.out.println("Payment completed using Cash.");
        }

        @Override
        void deliverOrder() {
            System.out.println("Order collected from store.");
        }
    }

    // Main method
    public static void main(String[] args) {

        System.out.println("Online Order:");
        OrderProcess onlineOrder = new OnlineOrder();
        onlineOrder.processOrder();

        System.out.println();

        System.out.println("Store Order:");
        OrderProcess storeOrder = new StoreOrder();
        storeOrder.processOrder();
    }
}
