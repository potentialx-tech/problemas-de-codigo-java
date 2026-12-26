import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SolutionTest {
    @Test
    void ejemplo1() {
        int[] nums = {100, 4, 200, 1, 3, 2};
        assertEquals(4, new Solution().longestConsecutive(nums));
    }

    @Test
    void ejemplo2() {
        int[] nums = {0, 3, 7, 2, 5, 8, 4, 6, 0, 1};
        assertEquals(9, new Solution().longestConsecutive(nums));
    }

    @Test
    void ejemplo3() {
        int[] nums = {1, 0, 1, 2};
        assertEquals(3, new Solution().longestConsecutive(nums));
    }
}
