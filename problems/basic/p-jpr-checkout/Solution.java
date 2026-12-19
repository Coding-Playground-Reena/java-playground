import java.util.Scanner;

public class Solution {
    // TODO: subtotal()、discount()、shippingFee()、checkout()

    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        int n = Integer.parseInt(scn.nextLine().trim());
        for (int i = 0; i < n; i++) {
            String[] p = scn.nextLine().trim().split(" +");
            String[] q = scn.nextLine().trim().split(" +");
            int[] prices = new int[p.length], quantities = new int[q.length];
            for (int j = 0; j < p.length; j++) prices[j] = Integer.parseInt(p[j]);
            for (int j = 0; j < q.length; j++) quantities[j] = Integer.parseInt(q[j]);
            System.out.println("=== Order " + (char) ('A' + i) + " ===");
            // TODO: 呼叫 checkout
        }
    }
}
