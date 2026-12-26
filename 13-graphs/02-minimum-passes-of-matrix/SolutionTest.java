import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void ejemplo1() {
        int[][] grid = {{2, 1, 1}, {1, 1, 0}, {0, 1, 1}};
        assertEquals(4, new Solution().orangesRotting(grid));
    }

    @Test
    void ejemplo2() {
        int[][] grid = {{2, 1, 1}, {0, 1, 1}, {1, 0, 1}};
        assertEquals(-1, new Solution().orangesRotting(grid));
    }

    @Test
    void ejemplo3() {
        int[][] grid = {{0, 2}};
        assertEquals(0, new Solution().orangesRotting(grid));
    }
}
