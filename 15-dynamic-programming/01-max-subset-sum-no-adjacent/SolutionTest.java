import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SolutionTest {
    Solution s = new Solution();

    @Test
    void ejemplo1() {
        assertEquals(4, s.rob(new int[]{1, 2, 3, 1}));
    }

    @Test
    void ejemplo2() {
        assertEquals(12, s.rob(new int[]{2, 7, 9, 3, 1}));
    }
}
