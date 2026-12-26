public class Solution {
    public double champagneTower(int poured, int qRow, int qGlass) {
        // lo que pasa por cada copa del renglón actual
        double[] row = new double[]{poured};
        for (int r = 0; r < qRow; r++) {
            double[] next = new double[r + 2];
            for (int c = 0; c <= r; c++) {
                // se queda con 1; el resto, mitad y mitad
                double overflow = (row[c] - 1) / 2.0;
                if (overflow > 0) {
                    next[c] += overflow;
                    next[c + 1] += overflow;
                }
            }
            row = next;
        }
        return Math.min(1.0, row[qGlass]);
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println(s.champagneTower(1, 1, 1));
        System.out.println(s.champagneTower(2, 1, 1));
        System.out.println(s.champagneTower(100000009, 33, 17));
    }
}
