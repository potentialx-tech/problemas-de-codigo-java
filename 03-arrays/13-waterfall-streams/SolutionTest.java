import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void ejemplo1() {
        double r = new Solution().champagneTower(1, 1, 1);
        assertEquals(0.0, r, 1e-9);
    }

    @Test
    void ejemplo2() {
        double r = new Solution().champagneTower(2, 1, 1);
        assertEquals(0.5, r, 1e-9);
    }

    @Test
    void ejemplo3() {
        double r = new Solution().champagneTower(100000009, 33, 17);
        assertEquals(1.0, r, 1e-9);
    }
}
