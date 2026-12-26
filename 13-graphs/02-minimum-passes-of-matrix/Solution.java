import java.util.*;

public class Solution {
    static final int[][] DIRS = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    public int orangesRotting(int[][] grid) {
        int rows = grid.length, cols = grid[0].length;
        Deque<int[]> queue = new ArrayDeque<>();
        int fresh = 0;
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid[r][c] == 2) queue.add(new int[]{r, c});
                else if (grid[r][c] == 1) fresh++;
            }
        }
        int minutes = 0;
        while (!queue.isEmpty() && fresh > 0) {
            int size = queue.size();    // la tanda del minuto
            for (int i = 0; i < size; i++) {
                int[] cell = queue.poll();
                for (int[] d : DIRS) {
                    int r = cell[0] + d[0], c = cell[1] + d[1];
                    if (r < 0 || r >= rows || c < 0 || c >= cols) continue;
                    if (grid[r][c] != 1) continue;
                    grid[r][c] = 2;
                    fresh--;
                    queue.add(new int[]{r, c});
                }
            }
            minutes++;
        }
        return fresh == 0 ? minutes : -1;
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        int[][] uno = {{2, 1, 1}, {1, 1, 0}, {0, 1, 1}};
        int[][] dos = {{2, 1, 1}, {0, 1, 1}, {1, 0, 1}};
        int[][] tres = {{0, 2}};
        System.out.println(s.orangesRotting(uno));
        System.out.println(s.orangesRotting(dos));
        System.out.println(s.orangesRotting(tres));
    }
}
