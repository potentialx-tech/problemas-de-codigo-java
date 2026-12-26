import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void ejemplo1() {
        assertEquals(1, new Solution().thirdMax(new int[]{3, 2, 1}));
    }

    @Test
    void ejemplo2() {
        assertEquals(2, new Solution().thirdMax(new int[]{1, 2}));
    }

    @Test
    void ejemplo3() {
        assertEquals(1, new Solution().thirdMax(new int[]{2, 2, 3, 1}));
    }
}
