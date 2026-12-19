import java.util.Scanner;

public class Solution {
    static int subtotal(int[] prices, int[] quantities) {
        int s = 0;
        for (int i = 0; i < prices.length; i++) s += prices[i] * quantities[i];
        return s;
    }

    static int discount(int subtotal) {
        return subtotal >= 1000 ? subtotal / 10 : 0;
    }

    static int shippingFee(int subtotal) {
        return subtotal < 1000 ? 80 : 0;
    }

    static int checkout(int[] prices, int[] quantities) {
        int sub = subtotal(prices, quantities);
        int dis = discount(sub);
        int ship = shippingFee(sub);
        System.out.println("Subtotal: " + sub);
        System.out.println("Discount: " + dis);
        System.out.println("Shipping: " + ship);
        return sub - dis + ship;
    }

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
            System.out.println("Total: " + checkout(prices, quantities));
        }
    }
}
