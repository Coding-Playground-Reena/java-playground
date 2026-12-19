import java.util.ArrayList;
import java.util.Scanner;

public class Solution {
    static String calculate_total(ArrayList<Double> cart) {
        double total = 0;
        for (double p : cart) total += p;
        if (total >= 1000) total *= 0.9;
        else if (total > 500) total *= 0.95;
        return String.format("%.2f", total);
    }

    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        ArrayList<Double> cart = new ArrayList<>();
        for (String t : scn.nextLine().trim().split(" +")) cart.add(Double.parseDouble(t));
        System.out.println("Final price: " + calculate_total(cart));
    }
}
