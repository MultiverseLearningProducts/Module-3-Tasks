// DinnerSplitter.java
// An interactive Java application to split a dinner bill among friends.
// Each friend enters their name and contribution, and the app calculates
// how much each person should have paid, and who owes or gets money.
//
// Author: [Your Name]
// Date: 2025-06-02

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class RefactoredCode {
    /**
     * Represents a friend participating in the dinner split.
     */
    static class Friend {
        String name;           // Friend's name
        double contribution;   // Amount contributed by the friend

        Friend(String name, double contribution) {
            this.name = name;
            this.contribution = contribution;
        }
    }

    /**
     * Main entry point for the DinnerSplitter application.
     * Handles user input, calculation, and output.
     * @param args Command-line arguments (not used)
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the number of friends: ");
        int numFriends = readPositiveInt(scanner);
        List<Friend> friends = new ArrayList<>();
        double total = 0.0;

        // Collect each friend's name and contribution
        for (int i = 0; i < numFriends; i++) {
            System.out.print("Enter name for friend " + (i + 1) + ": ");
            String name = scanner.nextLine().trim();
            System.out.print("Enter contribution for " + name + ": £");
            double contribution = readPositiveDouble(scanner);
            friends.add(new Friend(name, contribution));
            total += contribution;
        }

        double split = numFriends > 0 ? total / numFriends : 0.0;
        System.out.printf("\nTotal bill: £%.2f\n", total);

        // Display each friend's payment status
        for (Friend friend : friends) {
            double diff = friend.contribution - split;
            String status;
            if (Math.abs(diff) < 0.01) {
                status = "settled";
            } else if (diff > 0) {
                status = String.format("gets £%.2f", diff);
            } else {
                status = String.format("owes £%.2f", -diff);
            }
            System.out.printf("%s paid £%.2f, should pay £%.2f (%s)\n", friend.name, friend.contribution, split, status);
        }
        scanner.close();
    }

    /**
     * Reads a positive integer from the user.
     * Prompts until a valid positive integer is entered.
     * @param scanner Scanner for user input
     * @return A positive integer
     */
    private static int readPositiveInt(Scanner scanner) {
        while (true) {
            try {
                int value = Integer.parseInt(scanner.nextLine().trim());
                if (value > 0) return value;
            } catch (NumberFormatException ignored) {}
            System.out.print("Please enter a valid positive integer: ");
        }
    }

    /**
     * Reads a non-negative double from the user.
     * Prompts until a valid non-negative number is entered.
     * @param scanner Scanner for user input
     * @return A non-negative double
     */
    private static double readPositiveDouble(Scanner scanner) {
        while (true) {
            try {
                double value = Double.parseDouble(scanner.nextLine().trim());
                if (value >= 0) return value;
            } catch (NumberFormatException ignored) {}
            System.out.print("Please enter a valid non-negative number: £");
        }
    }
}

