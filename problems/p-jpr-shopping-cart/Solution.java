import java.util.ArrayList;
import java.util.Scanner;

public class Solution {
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        ArrayList<String> cart = new ArrayList<>();
        for (int i = 1; i <= 5; i++) {
            System.out.print("Please input product " + i + ": ");
            String p = scn.nextLine().trim();
            if (cart.contains(p)) cart.remove(p);
            else cart.add(p);
        }
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < cart.size(); i++) {
            if (i > 0) sb.append(", ");
            sb.append("\"").append(cart.get(i)).append("\"");
        }
        sb.append("]");
        System.out.println("Final shopping cart: " + sb);
        System.out.println("Total " + cart.size() + " product(s).");
    }
}
