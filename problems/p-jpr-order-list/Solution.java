import java.util.ArrayList;
import java.util.Scanner;

public class Solution {
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        String item = scn.nextLine().trim();
        String del = scn.nextLine().trim();
        ArrayList<String> order = new ArrayList<>();
        order.add("toast");
        order.add("coffee");
        order.add("egg");
        order.add(item);
        order.add(0, "juice");
        order.remove(1);
        String removed = order.remove(1);
        System.out.println("Ordered item: " + item);
        System.out.println("Removed item: " + removed);
        if (!order.remove(del)) System.out.println("Delete Error");
        System.out.println("Current order list: " + order);
        System.out.println("Total items: " + order.size());
    }
}
