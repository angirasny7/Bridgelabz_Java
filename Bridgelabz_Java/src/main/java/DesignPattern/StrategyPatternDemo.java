
package DesignPattern;

/*
 * Pattern 21: Strategy Pattern
 * Select different payment methods at runtime.
 */

public class StrategyPatternDemo {

    // Strategy interface
    interface PaymentStrategy {
        void pay(double amount);
    }

    // Cash payment strategy
    static class CashPayment implements PaymentStrategy {

        @Override
        public void pay(double amount) {
            System.out.println("Paid Rs. " + amount + " using Cash.");
        }
    }

    // Card payment strategy
    static class CardPayment implements PaymentStrategy {

        private String cardNumber;

        public CardPayment(String cardNumber) {
            this.cardNumber = cardNumber;
        }

        @Override
        public void pay(double amount) {
            System.out.println(
                    "Paid Rs. " + amount + " using Card ending with "
                            + cardNumber.substring(cardNumber.length() - 4)
            );
        }
    }

    // UPI payment strategy
    static class UPIPayment implements PaymentStrategy {

        private String upiId;

        public UPIPayment(String upiId) {
            this.upiId = upiId;
        }

        @Override
        public void pay(double amount) {
            System.out.println(
                    "Paid Rs. " + amount + " using UPI ID: " + upiId
            );
        }
    }

    // Context class
    static class PaymentContext {

        private PaymentStrategy strategy;

        // Set payment strategy at runtime
        public void setPaymentStrategy(PaymentStrategy strategy) {
            this.strategy = strategy;
        }

        // Execute selected payment strategy
        public void makePayment(double amount) {

            if (strategy == null) {
                System.out.println("Please select a payment method.");
                return;
            }

            strategy.pay(amount);
        }
    }

    // Main method
    public static void main(String[] args) {

        PaymentContext payment = new PaymentContext();

        // Select cash payment
        payment.setPaymentStrategy(new CashPayment());
        payment.makePayment(500);

        // Select card payment
        payment.setPaymentStrategy(new CardPayment("1234567812345678"));
        payment.makePayment(1200);

        // Select UPI payment
        payment.setPaymentStrategy(new UPIPayment("user@upi"));
        payment.makePayment(750);
    }
}
