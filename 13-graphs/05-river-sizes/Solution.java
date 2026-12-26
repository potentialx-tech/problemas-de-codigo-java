public class Solution {
    public int maxAreaOfIsland(int[][] grid) {
        int best = 0;
        for (int r = 0; r < grid.length; r++) {
            for (int c = 0; c < grid[0].length; c++) {
                if (grid[r][c] == 1) {
                    best = Math.max(best, area(grid, r, c));
                }
            }
        }
        return best;
    }

    private int area(int[][] grid, int r, int c) {
        // casos base: fuera de la cuadrícula, o agua
        if (r < 0 || r >= grid.length) return 0;
        if (c < 0 || c >= grid[0].length) return 0;
        if (grid[r][c] != 1) return 0;
        grid[r][c] = 0;   // la hundimos: no se vuelve a contar
        return 1 + area(grid, r + 1, c) + area(grid, r - 1, c)
                 + area(grid, r, c + 1) + area(grid, r, c - 1);
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        int[][] uno = {
            {0,0,1,0,0,0,0,1,0,0,0,0,0},
            {0,0,0,0,0,0,0,1,1,1,0,0,0},
            {0,1,1,0,1,0,0,0,0,0,0,0,0},
            {0,1,0,0,1,1,0,0,1,0,1,0,0},
            {0,1,0,0,1,1,0,0,1,1,1,0,0},
            {0,0,0,0,0,0,0,0,0,0,1,0,0},
            {0,0,0,0,0,0,0,1,1,1,0,0,0},
            {0,0,0,0,0,0,0,1,1,0,0,0,0}
        };
        int[][] dos = {{0,0,0,0,0,0,0,0}};
        int[][] tres = {{1,1,0},{1,0,0},{0,0,1}};
        System.out.println(s.maxAreaOfIsland(uno));
        System.out.println(s.maxAreaOfIsland(dos));
        System.out.println(s.maxAreaOfIsland(tres));
    }
}
