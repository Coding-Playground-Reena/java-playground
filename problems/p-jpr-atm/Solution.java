import java.util.Scanner;

public class Solution {
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        int balance = 1000;
        boolean loggedIn = false;
        for (int attempt = 0; attempt < 3; attempt++) {
            System.out.print("Enter password: ");
            String pw = scn.nextLine().trim();
            if (pw.equals("1234")) {
                System.out.println("Login successful");
                loggedIn = true;
                break;
            }
            if (attempt < 2) System.out.println("Wrong password, " + (2 - attempt) + " tries left");
        }
        if (!loggedIn) {
            System.out.println("Account locked");
            return;
        }
        while (true) {
            System.out.print("Enter amount to withdraw: ");
            int amount = Integer.parseInt(scn.nextLine().trim());
            if (amount == 0) {
                System.out.println("Transaction complete. Remaining balance: $" + balance);
                break;
            }
            if (amount < 0) {
                System.out.println("Invalid amount.");
                continue;
            }
            if (amount > balance) {
                System.out.println("Insufficient funds.");
                continue;
            }
            balance -= amount;
            System.out.println("Withdrawn $" + amount + ". Remaining balance: $" + balance);
        }
    }
}
