import java.util.Scanner;

public class Solution {
    static boolean isPrime(int x) {
        if (x < 2) return false;
        for (int i = 2; (long) i * i <= x; i++) if (x % i == 0) return false;
        return true;
    }

    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        System.out.print("Please input number n: ");
        int n = scn.nextInt() + 1;
        while (!isPrime(n)) n++;
        System.out.println("Finding result: " + n);
    }
}
