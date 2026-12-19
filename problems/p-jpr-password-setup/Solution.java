import java.util.Scanner;

public class Solution {
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        System.out.print("Enter your username: ");
        String user = scn.nextLine().trim();
        if (!user.startsWith("user_")) {
            System.out.println("Username Error");
            return;
        }
        System.out.print("Set your password: ");
        String pw = scn.nextLine();
        if (pw.length() < 8) {
            System.out.println("Password too short. Try again.");
            System.out.print("Set your password again: ");
            pw = scn.nextLine();
            if (pw.length() < 8) {
                System.out.println("Password Setup Failed");
                return;
            }
        }
        System.out.println("Password Setup Success");
        System.out.println("Welcome " + user.substring(5));
        System.out.println("Your password is " + "******" + pw.substring(6));
    }
}
