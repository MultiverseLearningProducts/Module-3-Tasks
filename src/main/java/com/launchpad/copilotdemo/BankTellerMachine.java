import java.util.Scanner;

/**
 * BankTellerMachine simulates a simple ATM allowing withdrawals in £5, £10, and £20 denominations.
 * The user starts with an initial balance and can make withdrawals until they choose to exit or funds are insufficient.
 *
 * Author: [Your Name]
 * Date: 2025-06-02
 */
public class BankTellerMachine {
    /**
     * Entry point for the BankTellerMachine application.
     * @param args Command-line arguments (not used)
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double balance = getInitialBalance(scanner);
        System.out.printf("\nWelcome! Your starting balance is £%.2f\n", balance);
        while (true) {
            System.out.printf("\nCurrent balance: £%.2f\n", balance);
            int amount = getWithdrawalAmount(scanner);
            if (amount == 0) {
                System.out.println("Thank you for using the Bank Teller Machine. Goodbye!");
                break;
            }
            if (isValidDenomination(amount) && canWithdraw(balance, amount)) {
                balance -= amount;
                System.out.printf("Withdrawal successful! You withdrew £%d. New balance: £%.2f\n", amount, balance);
            } else if (!isValidDenomination(amount)) {
                System.out.println("Invalid denomination. Please enter £5, £10, or £20 only.");
            } else {
                System.out.println("Insufficient funds for this withdrawal.");
            }
        }
        scanner.close();
    }

    /**
     * Prompts the user for the initial account balance.
     * @param scanner Scanner for user input
     * @return The initial balance as a double
     */
    private static double getInitialBalance(Scanner scanner) {
        System.out.print("Enter your initial account balance (in pounds): £");
        while (true) {
            try {
                double balance = Double.parseDouble(scanner.nextLine().trim());
                if (balance >= 0) return balance;
            } catch (NumberFormatException ignored) {}
            System.out.print("Please enter a valid non-negative number: £");
        }
    }

    /**
     * Prompts the user for a withdrawal amount or exit command.
     * @param scanner Scanner for user input
     * @return The withdrawal amount (0 to exit)
     */
    private static int getWithdrawalAmount(Scanner scanner) {
        System.out.print("Enter amount to withdraw (£5, £10, £20) or 0 to exit: £");
        while (true) {
            try {
                int amount = Integer.parseInt(scanner.nextLine().trim());
                if (amount == 0 || amount == 5 || amount == 10 || amount == 20) return amount;
            } catch (NumberFormatException ignored) {}
            System.out.print("Please enter £5, £10, £20, or 0 to exit: £");
        }
    }

    /**
     * Checks if the withdrawal amount is a valid denomination.
     * @param amount The amount to check
     * @return True if valid, false otherwise
     */
    private static boolean isValidDenomination(int amount) {
        return amount == 5 || amount == 10 || amount == 20;
    }

    /**
     * Checks if the withdrawal can be made with the current balance.
     * @param balance The current account balance
     * @param amount The withdrawal amount
     * @return True if withdrawal is possible, false otherwise
     */
    private static boolean canWithdraw(double balance, int amount) {
        return amount <= balance;
    }
}
