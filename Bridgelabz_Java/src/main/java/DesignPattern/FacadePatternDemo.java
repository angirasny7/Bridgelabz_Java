
package DesignPattern;

import java.util.HashMap;
import java.util.Map;

/*
 * Pattern 10: Facade Pattern
 * Provides a simple interface to access multiple banking services.
 */

public class FacadePatternDemo {

    // Account Service
    static class AccountService {

        public boolean validateAccount(String accountNumber) {
            return accountNumber != null &&
                    accountNumber.startsWith("ACC");
        }
    }

    // Balance Service
    static class BalanceService {

        private Map<String, Double> balances = new HashMap<>();

        public BalanceService() {
            balances.put("ACC101", 5000.0);
            balances.put("ACC102", 3000.0);
        }

        public double getBalance(String accountNumber) {
            return balances.getOrDefault(accountNumber, 0.0);
        }

        public void updateBalance(String accountNumber, double amount) {
            balances.put(accountNumber, amount);
        }
    }

    // Transaction Service
    static class TransactionService {

        public void transfer(double amount) {
            System.out.println("Transaction of Rs. " +
                    amount + " completed successfully.");
        }
    }

    // Bank Facade
    static class BankFacade {

        private AccountService accountService;
        private BalanceService balanceService;
        private TransactionService transactionService;

        public BankFacade() {
            accountService = new AccountService();
            balanceService = new BalanceService();
            transactionService = new TransactionService();
        }

        // Client uses this method to transfer money
        public void transferMoney(
                String senderAccount,
                String receiverAccount,
                double amount) {

            // Validate both accounts
            if (!accountService.validateAccount(senderAccount) ||
                    !accountService.validateAccount(receiverAccount)) {

                System.out.println("Invalid account details.");
                return;
            }

            // Check sender balance
            double senderBalance =
                    balanceService.getBalance(senderAccount);

            if (amount <= 0 || senderBalance < amount) {
                System.out.println("Insufficient balance or invalid amount.");
                return;
            }

            // Update account balances
            double receiverBalance =
                    balanceService.getBalance(receiverAccount);

            balanceService.updateBalance(
                    senderAccount, senderBalance - amount);

            balanceService.updateBalance(
                    receiverAccount, receiverBalance + amount);

            // Complete transaction
            transactionService.transfer(amount);

            System.out.println("Remaining Balance: Rs. " +
                    balanceService.getBalance(senderAccount));
        }
    }

    // Main method
    public static void main(String[] args) {

        // Client interacts only with BankFacade
        BankFacade bank = new BankFacade();

        bank.transferMoney("ACC101", "ACC102", 1000.0);
    }
}
