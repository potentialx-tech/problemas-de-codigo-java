import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SolutionTest {
    private final Solution s = new Solution();

    @Test
    void ejemplo1() {
        assertEquals(5, s.minimumWaitingTime(new int[]{5, 1, 3}));
    }

    @Test
    void ejemplo2() {
        assertEquals(9, s.minimumWaitingTime(new int[]{2, 2, 7, 1}));
    }

    @Test
    void ejemplo3() {
        assertEquals(0, s.minimumWaitingTime(new int[]{4}));
    }
}
