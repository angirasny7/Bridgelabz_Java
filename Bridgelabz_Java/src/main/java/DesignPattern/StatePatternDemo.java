
package DesignPattern;

/*
 * Pattern 20: State Pattern
 * Change ATM behavior based on its current state.
 */

public class StatePatternDemo {

    // State interface
    interface State {
        void insertCard();
        void enterPin();
        void withdraw();
    }

    // Context class
    static class ATMContext {

        private State currentState;

        public ATMContext() {
            currentState = new NoCardState();
        }

        public void setState(State state) {
            currentState = state;
        }

        public void insertCard() {
            currentState.insertCard();
        }

        public void enterPin() {
            currentState.enterPin();
        }

        public void withdraw() {
            currentState.withdraw();
        }
    }

    // State when no card is inserted
    static class NoCardState implements State {

        private ATMContext atm;

        public NoCardState(ATMContext atm) {
            this.atm = atm;
        }

        public NoCardState() {
            this.atm = null;
        }

        @Override
        public void insertCard() {
            System.out.println("Card inserted successfully.");

            if (atm != null) {
                atm.setState(new HasCardState(atm));
            }
        }

        @Override
        public void enterPin() {
            System.out.println("Please insert your card first.");
        }

        @Override
        public void withdraw() {
            System.out.println("Please insert your card first.");
        }
    }

    // State when card is inserted
    static class HasCardState implements State {

        private ATMContext atm;

        public HasCardState(ATMContext atm) {
            this.atm = atm;
        }

        @Override
        public void insertCard() {
            System.out.println("Card is already inserted.");
        }

        @Override
        public void enterPin() {
            System.out.println("PIN entered successfully.");

            atm.setState(new AuthorizedState(atm));
        }

        @Override
        public void withdraw() {
            System.out.println("Please enter your PIN first.");
        }
    }

    // State after successful PIN verification
    static class AuthorizedState implements State {

        private ATMContext atm;

        public AuthorizedState(ATMContext atm) {
            this.atm = atm;
        }

        @Override
        public void insertCard() {
            System.out.println("Card is already inserted.");
        }

        @Override
        public void enterPin() {
            System.out.println("PIN already verified.");
        }

        @Override
        public void withdraw() {
            System.out.println("Withdrawal successful.");

            atm.setState(new NoCardState(atm));
            System.out.println("Please collect your card.");
        }
    }

    // Main method
    public static void main(String[] args) {

        ATMContext atm = new ATMContext();

        // Insert card
        atm.insertCard();

        // Enter PIN
        atm.enterPin();

        // Withdraw money
        atm.withdraw();

        // Try withdrawal again
        atm.withdraw();
    }
}
