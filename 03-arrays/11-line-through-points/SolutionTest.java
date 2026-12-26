import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void ejemplo1() {
        int[][] p = {{1, 1}, {2, 2}, {3, 3}};
        assertEquals(3, new Solution().maxPoints(p));
    }

    @Test
    void ejemplo2() {
        int[][] p = {{1, 1}, {3, 2}, {5, 3}, {4, 1}, {2, 3}, {1, 4}};
        assertEquals(4, new Solution().maxPoints(p));
    }
}
