import java.util.HashMap;
import java.util.Map;

public class Solution {
    public int maxPoints(int[][] points) {
        int n = points.length;
        if (n <= 2) return n;
        int best = 0;
        for (int i = 0; i < n; i++) {
            // pendientes vistas desde el ancla i
            Map<String, Integer> slopes = new HashMap<>();
            int localBest = 0;
            for (int j = i + 1; j < n; j++) {
                int dx = points[j][0] - points[i][0];
                int dy = points[j][1] - points[i][1];
                int g = gcd(Math.abs(dx), Math.abs(dy));
                dx /= g;
                dy /= g;
                // un solo signo para la misma recta
                if (dx < 0 || (dx == 0 && dy < 0)) {
                    dx = -dx;
                    dy = -dy;
                }
                String key = dx + "/" + dy;
                int count = slopes.merge(key, 1, Integer::sum);
                localBest = Math.max(localBest, count);
            }
            best = Math.max(best, localBest + 1);
        }
        return best;
    }

    private int gcd(int a, int b) {
        while (b != 0) {
            int t = a % b;
            a = b;
            b = t;
        }
        return a;
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        int[][] a = {{1, 1}, {2, 2}, {3, 3}};
        int[][] b = {{1, 1}, {3, 2}, {5, 3}, {4, 1}, {2, 3}, {1, 4}};
        System.out.println(s.maxPoints(a));
        System.out.println(s.maxPoints(b));
    }
}
