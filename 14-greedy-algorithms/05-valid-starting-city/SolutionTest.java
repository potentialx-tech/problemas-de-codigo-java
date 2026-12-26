import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SolutionTest {
    private final Solution s = new Solution();

    @Test
    void ejemplo1() {
        assertEquals(1, s.validStartingCity(new int[]{30, 20, 10},
                new int[]{1, 3, 2}, 10));
    }

    @Test
    void ejemplo2() {
        assertEquals(0, s.validStartingCity(new int[]{10, 40, 10},
                new int[]{5, 0, 1}, 10));
    }

    @Test
    void ejemplo3() {
        assertEquals(2, s.validStartingCity(new int[]{20, 30, 10},
                new int[]{1, 0, 5}, 10));
    }
}
