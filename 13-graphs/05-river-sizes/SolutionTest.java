import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SolutionTest {
    private final Solution s = new Solution();

    @Test
    void ejemplo1() {
        int[][] grid = {
            {0,0,1,0,0,0,0,1,0,0,0,0,0},
            {0,0,0,0,0,0,0,1,1,1,0,0,0},
            {0,1,1,0,1,0,0,0,0,0,0,0,0},
            {0,1,0,0,1,1,0,0,1,0,1,0,0},
            {0,1,0,0,1,1,0,0,1,1,1,0,0},
            {0,0,0,0,0,0,0,0,0,0,1,0,0},
            {0,0,0,0,0,0,0,1,1,1,0,0,0},
            {0,0,0,0,0,0,0,1,1,0,0,0,0}
        };
        assertEquals(6, s.maxAreaOfIsland(grid));
    }

    @Test
    void ejemplo2() {
        int[][] grid = {{0,0,0,0,0,0,0,0}};
        assertEquals(0, s.maxAreaOfIsland(grid));
    }

    @Test
    void ejemplo3() {
        int[][] grid = {{1,1,0},{1,0,0},{0,0,1}};
        assertEquals(3, s.maxAreaOfIsland(grid));
    }
}
