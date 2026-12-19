import java.util.Scanner;

public class Solution {
    static final String[] HEAD = {"09505831", "54219897", "17469638"};

    static int prize(String inv) {
        String num = inv.substring(1);
        if (Character.isLowerCase(inv.charAt(0))) num = new StringBuilder(num).reverse().toString();
        if (num.equals("21981893")) return 10000000;
        if (num.equals("39597522")) return 2000000;
        for (String h : HEAD) if (num.equals(h)) return 200000;
        int[] len = {7, 6, 5, 4, 3};
        int[] money = {40000, 10000, 4000, 1000, 200};
        for (int i = 0; i < len.length; i++)
            for (String h : HEAD)
                if (num.substring(8 - len[i]).equals(h.substring(8 - len[i]))) return money[i];
        return 0;
    }

    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        int n = Integer.parseInt(scn.nextLine().trim());
        int total = 0;
        for (int i = 0; i < n; i++) total += prize(scn.nextLine().trim());
        System.out.println(total);
    }
}
