import java.util.Scanner;

public class Solution {
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        String name = scn.nextLine();
        String age = scn.nextLine();
        String hobby = scn.nextLine();
        System.out.println("In a distant future, the adventurer named " + name + ", at the age of " + age + ", will change the fate of the world through their love for " + hobby + ".");
    }
}
