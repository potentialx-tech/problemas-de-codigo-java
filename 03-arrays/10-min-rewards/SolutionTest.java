import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void ejemplo1() {
        assertEquals(5, new Solution().candy(new int[]{1, 0, 2}));
    }

    @Test
    void ejemplo2() {
        assertEquals(4, new Solution().candy(new int[]{1, 2, 2}));
    }

    @Test
    void ejemplo3() {
        int[] ratings = {1, 3, 4, 5, 2};
        assertEquals(11, new Solution().candy(ratings));
    }
}
