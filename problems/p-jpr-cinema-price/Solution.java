import java.util.Arrays;
import java.util.Scanner;

public class Solution {
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        System.out.print("Enter number of audiences: ");
        int n = scn.nextInt();
        int[] tickets = new int[n];
        int[] totals = new int[n];
        for (int i = 0; i < n; i++) {
            while (true) {
                System.out.print("Please enter tickets for audience " + (i + 1) + ": ");
                int t = scn.nextInt();
                if (t < 0) {
                    System.out.println("Invalid input. Please enter a non-negative number.");
                    continue;
                }
                tickets[i] = t;
                break;
            }
            totals[i] = (int) Math.round(tickets[i] * 250 * (tickets[i] >= 4 ? 0.9 : 1.0));
        }
        for (int i = 0; i < n; i++) {
            System.out.println("Audience " + (i + 1) + " bought " + tickets[i] + " tickets, Total = " + totals[i] + " dollar");
        }
        System.out.println("Final totals = " + Arrays.toString(totals));
    }
}
