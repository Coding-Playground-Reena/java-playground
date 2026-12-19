import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Scanner;

public class Solution {
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        ArrayList<String[]> courses = new ArrayList<>();
        courses.add(new String[]{"CS101", "Programming"});
        courses.add(new String[]{"MA101", "Calculus"});
        courses.add(new String[]{"PH101", "Physics"});
        LinkedHashMap<String, ArrayList<String>> students = new LinkedHashMap<>();
        students.put("Alice", new ArrayList<>(java.util.List.of("CS101", "MA101")));
        students.put("Bob", new ArrayList<>(java.util.List.of("PH101")));
        students.put("Charlie", new ArrayList<>(java.util.List.of("CS101", "PH101")));
        System.out.println("== Student Course Management System ==");
        while (true) {
            System.out.print("Enter your choice (1-5): ");
            int choice = Integer.parseInt(scn.nextLine().trim());
            if (choice == 1) {
                System.out.println("Course List:");
                for (String[] c : courses) System.out.println(c[0] + " - " + c[1]);
            } else if (choice == 2) {
                System.out.print("Enter the student's name: ");
                String name = scn.nextLine().trim();
                if (!students.containsKey(name)) {
                    System.out.println("Student not found.");
                } else {
                    System.out.println(name + "'s courses:");
                    for (String code : students.get(name))
                        for (String[] c : courses)
                            if (c[0].equals(code)) System.out.println(c[0] + " - " + c[1]);
                }
            } else if (choice == 3) {
                System.out.print("Enter new student name: ");
                String name = scn.nextLine().trim();
                System.out.print("Enter course codes separated by commas: ");
                ArrayList<String> codes = new ArrayList<>();
                for (String t : scn.nextLine().split(",")) codes.add(t.trim());
                students.put(name, codes);
            } else if (choice == 4) {
                System.out.print("Enter the course code: ");
                String code = scn.nextLine().trim();
                String title = null;
                for (String[] c : courses) if (c[0].equals(code)) title = c[1];
                if (title == null) {
                    System.out.println("Course not found.");
                } else {
                    System.out.println("Students enrolled in " + code + " - " + title + ":");
                    for (var e : students.entrySet())
                        if (e.getValue().contains(code)) System.out.println("- " + e.getKey());
                }
            } else if (choice == 5) {
                System.out.println("Program Exit");
                return;
            }
        }
    }
}
