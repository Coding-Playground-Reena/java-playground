import java.util.ArrayList;
import java.util.Scanner;

public class Solution {
    static ArrayList<int[]> walk(String commands) {
        int x = 0, y = 0, dx = 0, dy = 1;
        ArrayList<int[]> path = new ArrayList<>();
        path.add(new int[]{0, 0});
        for (char c : commands.toCharArray()) {
            if (c == 'B') {
                x -= dx;
                y -= dy;
                path.add(new int[]{x, y});
            } else if (c == 'R') {
                int t = dx;
                dx = -dy;
                dy = t;
            }
        }
        return path;
    }

    static String show(ArrayList<int[]> path) {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < path.size(); i++) {
            if (i > 0) sb.append(", ");
            sb.append("[").append(path.get(i)[0]).append(", ").append(path.get(i)[1]).append("]");
        }
        return sb.append("]").toString();
    }

    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        ArrayList<int[]> will = walk(scn.nextLine().trim());
        ArrayList<int[]> peter = walk(scn.nextLine().trim());
        int[] w = will.get(will.size() - 1), p = peter.get(peter.size() - 1);
        System.out.println("Will is at [" + w[0] + "," + w[1] + "].");
        System.out.println("Peter is at [" + p[0] + "," + p[1] + "].");
        System.out.println("Will's path: " + show(will));
        System.out.println("Peter's path: " + show(peter));
        System.out.println("Will's distance from origin: " + (Math.abs(w[0]) + Math.abs(w[1])));
        System.out.println("Peter's distance from origin: " + (Math.abs(p[0]) + Math.abs(p[1])));
    }
}
