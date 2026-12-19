import java.util.Scanner;

public class Solution {
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        System.out.print("Please Input your score: ");
        int s = Integer.parseInt(scn.nextLine().trim());
        if (s < 0 || s > 100) System.out.println("Input Error!");
        else if (s >= 90) System.out.println("Level A");
        else if (s >= 80) System.out.println("Level C");
        else if (s >= 70) System.out.println("Level C");
        else if (s >= 60) System.out.println("Level D");
        else System.out.println("Level F");
    }
}
