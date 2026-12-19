import java.util.HashMap;
import java.util.Scanner;

public class Solution {
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        HashMap<String, Boolean> map = new HashMap<>();
        while (true) {
            System.out.println("Please choose an operation:");
            System.out.println("1. Add student");
            System.out.println("2. Modify homework status");
            System.out.println("3. Delete student");
            System.out.println("4. Show all records");
            System.out.println("5. Exit");
            System.out.print("=> ");
            String choice = scn.nextLine().trim();
            if (choice.equals("1")) {
                System.out.print("Please enter student name: ");
                String name = scn.nextLine().trim();
                System.out.print("Has the homework been completed? (y/n): ");
                map.put(name, scn.nextLine().trim().equalsIgnoreCase("y"));
            } else if (choice.equals("2")) {
                System.out.print("Please enter the student name to modify: ");
                String name = scn.nextLine().trim();
                if (!map.containsKey(name)) {
                    System.out.println("Student not found.");
                } else {
                    System.out.print("Has the homework been completed? (y/n): ");
                    map.put(name, scn.nextLine().trim().equalsIgnoreCase("y"));
                }
            } else if (choice.equals("3")) {
                System.out.print("Please enter the student name to delete: ");
                String name = scn.nextLine().trim();
                if (map.remove(name) == null) System.out.println("Student not found.");
            } else if (choice.equals("4")) {
                System.out.println(map);
            } else if (choice.equals("5")) {
                System.out.println("System terminate.");
                return;
            } else {
                System.out.println("Invalid choice.");
            }
        }
    }
}
