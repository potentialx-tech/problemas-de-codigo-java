public class Solution {
    private boolean[][] row;
    private boolean[][] col;
    private boolean[][] box;

    public int[][] solveSudoku(int[][] board) {
        row = new boolean[9][10];
        col = new boolean[9][10];
        box = new boolean[9][10];
        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                int d = board[r][c];
                if (d != 0) {
                    row[r][d] = true;
                    col[c][d] = true;
                    box[(r / 3) * 3 + c / 3][d] = true;
                }
            }
        }
        solve(board, 0);
        return board;
    }

    private boolean solve(int[][] board, int pos) {
        if (pos == 81) return true;   // caso base: todas llenas
        int r = pos / 9, c = pos % 9;
        if (board[r][c] != 0) return solve(board, pos + 1);
        int k = (r / 3) * 3 + c / 3;   // bloque de 0 a 8
        for (int d = 1; d <= 9; d++) {
            if (row[r][d] || col[c][d] || box[k][d]) continue;
            board[r][c] = d;   // colocar
            row[r][d] = col[c][d] = box[k][d] = true;
            if (solve(board, pos + 1)) return true;
            board[r][c] = 0;   // backtracking: borrar
            row[r][d] = col[c][d] = box[k][d] = false;
        }
        return false;
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        print(s.solveSudoku(B1));
        System.out.println();
        print(s.solveSudoku(B2));
    }

    private static void print(int[][] board) {
        for (int[] fila : board) {
            StringBuilder sb = new StringBuilder();
            for (int d : fila) sb.append(d).append(' ');
            System.out.println(sb.toString().trim());
        }
    }

    static final int[][] B1 = {
        {5, 3, 0, 0, 7, 0, 0, 0, 0},
        {6, 0, 0, 1, 9, 5, 0, 0, 0},
        {0, 9, 8, 0, 0, 0, 0, 6, 0},
        {8, 0, 0, 0, 6, 0, 0, 0, 3},
        {4, 0, 0, 8, 0, 3, 0, 0, 1},
        {7, 0, 0, 0, 2, 0, 0, 0, 6},
        {0, 6, 0, 0, 0, 0, 2, 8, 0},
        {0, 0, 0, 4, 1, 9, 0, 0, 5},
        {0, 0, 0, 0, 8, 0, 0, 7, 9}
    };

    static final int[][] B2 = {
        {0, 0, 3, 0, 2, 0, 6, 0, 0},
        {9, 0, 0, 3, 0, 5, 0, 0, 1},
        {0, 0, 1, 8, 0, 6, 4, 0, 0},
        {0, 0, 8, 1, 0, 2, 9, 0, 0},
        {7, 0, 0, 0, 0, 0, 0, 0, 8},
        {0, 0, 6, 7, 0, 8, 2, 0, 0},
        {0, 0, 2, 6, 0, 9, 5, 0, 0},
        {8, 0, 0, 2, 0, 3, 0, 0, 9},
        {0, 0, 5, 0, 1, 0, 3, 0, 0}
    };
}
