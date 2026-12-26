public class Solution {
    public static int numIslands(char[][] grid) {
        int islas = 0;
        for (int r = 0; r < grid.length; r++) {
            for (int c = 0; c < grid[0].length; c++) {
                if (grid[r][c] == '1') {
                    islas++;
                    hundir(grid, r, c); // borra toda la isla
                }
            }
        }
        return islas;
    }

    // DFS: vuelve agua toda la tierra conectada
    private static void hundir(char[][] grid, int r, int c) {
        if (r < 0 || r >= grid.length) return;
        if (c < 0 || c >= grid[0].length) return;
        if (grid[r][c] != '1') return;
        grid[r][c] = '0'; // la hundimos
        hundir(grid, r + 1, c);
        hundir(grid, r - 1, c);
        hundir(grid, r, c + 1);
        hundir(grid, r, c - 1);
    }

    public static void main(String[] args) {
        char[][] grid = {
            {'1', '1', '0', '0', '0'},
            {'1', '1', '0', '0', '0'},
            {'0', '0', '1', '0', '0'},
            {'0', '0', '0', '1', '1'}
        };
        System.out.println(numIslands(grid));
    }
}
