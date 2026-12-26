import java.util.HashSet;
import java.util.Set;

public class Solution {
    public int minAreaRect(int[][] points) {
        // cada punto como un solo entero: x * 40001 + y
        Set<Integer> seen = new HashSet<>();
        for (int[] p : points) {
            seen.add(p[0] * 40001 + p[1]);
        }
        int best = Integer.MAX_VALUE;
        for (int i = 0; i < points.length; i++) {
            for (int j = i + 1; j < points.length; j++) {
                int x1 = points[i][0], y1 = points[i][1];
                int x2 = points[j][0], y2 = points[j][1];
                // misma columna o misma fila: no es diagonal
                if (x1 == x2 || y1 == y2) continue;
                // ¿están las otras dos esquinas?
                int c1 = x1 * 40001 + y2, c2 = x2 * 40001 + y1;
                if (seen.contains(c1) && seen.contains(c2)) {
                    int area = Math.abs(x1 - x2) * Math.abs(y1 - y2);
                    best = Math.min(best, area);
                }
            }
        }
        return best == Integer.MAX_VALUE ? 0 : best;
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        int[][] a = {{1, 1}, {1, 3}, {3, 1}, {3, 3}, {2, 2}};
        int[][] b = {{1, 1}, {1, 3}, {3, 1}, {3, 3}, {4, 1}, {4, 3}};
        int[][] c = {{1, 1}, {2, 2}, {3, 3}};
        System.out.println(s.minAreaRect(a));
        System.out.println(s.minAreaRect(b));
        System.out.println(s.minAreaRect(c));
    }
}
