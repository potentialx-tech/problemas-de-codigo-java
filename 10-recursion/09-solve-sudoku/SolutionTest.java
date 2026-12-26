import static org.junit.jupiter.api.Assertions.assertArrayEquals;

import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void ejemplo1() {
        int[][] r = new Solution().solveSudoku(Solution.B1);
        assertArrayEquals(new int[]{5, 3, 4, 6, 7, 8, 9, 1, 2}, r[0]);
        assertArrayEquals(new int[]{3, 4, 5, 2, 8, 6, 1, 7, 9}, r[8]);
    }

    @Test
    void ejemplo2() {
        int[][] r = new Solution().solveSudoku(Solution.B2);
        assertArrayEquals(new int[]{4, 8, 3, 9, 2, 1, 6, 5, 7}, r[0]);
    }
}
