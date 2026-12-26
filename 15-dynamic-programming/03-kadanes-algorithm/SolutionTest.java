import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void ejemplo1() {
        int[] nums = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
        assertEquals(6, Solution.maxSubArray(nums));
    }

    @Test
    void ejemplo2() {
        assertEquals(1, Solution.maxSubArray(new int[]{1}));
    }

    @Test
    void ejemplo3() {
        int[] nums = {5, 4, -1, 7, 8};
        assertEquals(23, Solution.maxSubArray(nums));
    }
}
