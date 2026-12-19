import java.util.Scanner;

public class Solution {
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        double x1 = scn.nextDouble(), y1 = scn.nextDouble(), x2 = scn.nextDouble(), y2 = scn.nextDouble();
        double w = scn.nextDouble();
        double L = scn.nextDouble(), W = scn.nextDouble(), H = scn.nextDouble(), div = scn.nextDouble();
        double rateKm = scn.nextDouble(), rateKg = scn.nextDouble(), discount = scn.nextDouble();
        double minFee = scn.nextDouble(), maxFee = scn.nextDouble();
        double dist = Math.sqrt((x2 - x1) * (x2 - x1) + (y2 - y1) * (y2 - y1));
        double volW = L * W * H / div;
        double billW = Math.max(w, volW);
        double price = (dist * rateKm + billW * rateKg) * (1 - discount);
        price = Math.max(minFee, Math.min(maxFee, price));
        System.out.println("dist = " + String.format("%.2f", dist));
        System.out.println("billW = " + String.format("%.2f", billW));
        System.out.println("finalPrice = " + (int) price);
    }
}
