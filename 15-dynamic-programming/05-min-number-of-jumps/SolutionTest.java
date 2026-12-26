import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SolutionTest {
    Solution s = new Solution();

    @Test
    void ejemplo1() {
        assertEquals(2, s.jump(new int[]{2, 3, 1, 1, 4}));
    }

    @Test
    void ejemplo2() {
        assertEquals(2, s.jump(new int[]{2, 3, 0, 1, 4}));
    }
}
