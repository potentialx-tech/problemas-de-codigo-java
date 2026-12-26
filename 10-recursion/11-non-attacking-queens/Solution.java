public class Solution {
    private boolean[] cols, diag, anti;

    public int nonAttackingQueens(int n) {
        cols = new boolean[n];
        diag = new boolean[2 * n - 1];   // fila + col
        anti = new boolean[2 * n - 1];   // fila - col + n - 1
        return place(0, n);
    }

    private int place(int row, int n) {
        if (row == n) return 1;      // caso base
        int count = 0;
        for (int col = 0; col < n; col++) {
            int d = row + col;
            int a = row - col + n - 1;
            if (cols[col] || diag[d] || anti[a]) continue;
            cols[col] = diag[d] = anti[a] = true;
            count += place(row + 1, n);
            cols[col] = diag[d] = anti[a] = false;  // backtracking
        }
        return count;
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println(s.nonAttackingQueens(4));
        System.out.println(s.nonAttackingQueens(1));
        System.out.println(s.nonAttackingQueens(8));
    }
}
