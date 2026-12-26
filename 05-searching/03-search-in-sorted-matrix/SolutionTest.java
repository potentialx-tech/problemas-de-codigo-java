import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SolutionTest {
    private final int[][] m = {
        {1, 4, 7, 11, 15}, {2, 5, 8, 12, 19}, {3, 6, 9, 16, 22},
        {10, 13, 14, 17, 24}, {18, 21, 23, 26, 30}
    };

    @Test
    void ejemplo1() {
        assertTrue(new Solution().searchMatrix(m, 5));
    }

    @Test
    void ejemplo2() {
        assertFalse(new Solution().searchMatrix(m, 20));
    }
}
