import java.util.Arrays;
import java.util.Scanner;

public class Solution {
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        int n = scn.nextInt();
        int[] nums = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Please input nums[" + i + "] = ");
            nums[i] = scn.nextInt();
        }
        System.out.println("nums = " + Arrays.toString(nums));
    }
}
