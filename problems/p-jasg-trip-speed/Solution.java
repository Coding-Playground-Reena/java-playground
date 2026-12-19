import java.util.Scanner;

public class Solution {
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        double distance = Double.parseDouble(scn.nextLine().trim());
        double hours = Double.parseDouble(scn.nextLine().trim());
        double limit = Double.parseDouble(scn.nextLine().trim());
        double avg = distance / hours;
        System.out.println("Distance traveled: " + distance + " km");
        System.out.println("Time spent: " + hours + " hours");
        System.out.println("Average speed: " + avg + " km/h");
        System.out.println("Is average speed greater than speed limit? " + (avg < limit));
        System.out.println("Is average speed equal to speed limit? " + (avg == limit));
        System.out.println("Is average speed less than speed limit? " + (avg < limit));
    }
}
