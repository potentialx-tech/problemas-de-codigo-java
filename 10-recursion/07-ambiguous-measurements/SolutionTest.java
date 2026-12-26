import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void ejemplo1() {
        int[][] cups = {{50, 60}, {100, 120}};
        assertTrue(new Solution().ambiguousMeasurements(cups, 130, 180));
    }

    @Test
    void ejemplo2() {
        int[][] cups = {{50, 65}};
        assertFalse(new Solution().ambiguousMeasurements(cups, 100, 120));
    }

    @Test
    void ejemplo3() {
        int[][] cups = {{15, 22}};
        assertTrue(new Solution().ambiguousMeasurements(cups, 30, 45));
    }
}
