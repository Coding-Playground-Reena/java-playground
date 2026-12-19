import java.util.Arrays;

public class Solution {
    public static void main(String[] args) {
        int[][][] rooms = {
            {{1, 0, 1, 1, 0}, {1, 1, 1, 0, 1}, {0, 0, 1, 1, 1}, {1, 1, 0, 0, 1}},
            {{1, 1, 0, 1, 1}, {0, 1, 1, 1, 0}, {1, 0, 1, 1, 1}, {1, 1, 1, 0, 1}},
            {{0, 1, 1, 1, 0}, {1, 1, 1, 1, 1}, {1, 0, 1, 0, 1}, {1, 1, 1, 1, 1}}
        };
        int[] totals = new int[3];
        double best = -1;
        int bb = 0, bf = 0;
        StringBuilder sb = new StringBuilder();
        for (int b = 0; b < 3; b++) {
            for (int f = 0; f < 4; f++) {
                int occ = 0;
                for (int v : rooms[b][f]) occ += v;
                totals[b] += occ;
                double rate = occ * 100.0 / rooms[b][f].length;
                sb.append("Building " + (b + 1) + " - Floor " + (f + 1) + ": " + String.format("%.2f", rate) + "%\n");
                if (rate >= best) {
                    best = rate;
                    bb = b;
                    bf = f;
                }
            }
        }
        System.out.println("Total occupied rooms per building: " + Arrays.toString(totals));
        System.out.println("Occupancy rate for each floor:");
        System.out.print(sb);
        System.out.println("The floor with the highest occupancy rate: Building " + (bb + 1) + ", Floor " + (bf + 1) + " (" + String.format("%.2f", best) + "%)");
    }
}
