import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void ejemplo1() {
        int[][] p = {{1, 1}, {1, 3}, {3, 1}, {3, 3}, {2, 2}};
        assertEquals(4, new Solution().minAreaRect(p));
    }

    @Test
    void ejemplo2() {
        int[][] p = {{1, 1}, {1, 3}, {3, 1}, {3, 3}, {4, 1}, {4, 3}};
        assertEquals(2, new Solution().minAreaRect(p));
    }

    @Test
    void ejemplo3() {
        int[][] p = {{1, 1}, {2, 2}, {3, 3}};
        assertEquals(0, new Solution().minAreaRect(p));
    }
}
