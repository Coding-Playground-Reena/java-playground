import java.util.Scanner;

public class Solution {
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        int[] data = {10, 20, 30, 40, 50};
        System.out.print("Enter index: ");
        String a = scn.nextLine().trim();
        System.out.print("Enter divisor: ");
        String b = scn.nextLine().trim();
        try {
            int index = Integer.parseInt(a);
            int divisor = Integer.parseInt(b);
            System.out.println(data[index] / divisor);
        } catch (NumberFormatException e) {
            System.out.println("Error: please enter integers.");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Error: index out of range.");
        } catch (ArithmeticException e) {
            System.out.println("Error: cannot divide by zero.");
        } finally {
            System.out.println("Program finished.");
        }
    }
}
